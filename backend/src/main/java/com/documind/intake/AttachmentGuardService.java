package com.documind.intake;

import com.documind.document.DocumentRecord;
import java.io.*;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.*;

/** Keep the original bytes separate from review edits and detect later changes. */
@Service
public class AttachmentGuardService {
    private static final Set<String> BLOCKED = Set.of("exe","bat","cmd","sh","msi","js","vbs","jar");
    static final int LIMIT = 10 * 1024 * 1024;
    @Value("${documind.storage.dir}")
    private Path root;

    /** Return the last extension so a double extension cannot hide a program. */
    public String extension(String name) {
        // 1. Ignore trailing spaces and dots that Windows may remove.
        String clean = name.replaceFirst("[. ]+$", "").toLowerCase(Locale.ROOT);
        return clean.substring(clean.lastIndexOf('.') + 1);
    }

    /** Check the name before any text reader can open the attachment. */
    public boolean blocked(String name) {
        // 1. Reject scripts, installers and programs, including Windows stream names.
        return name.contains(":") || BLOCKED.contains(extension(name));
    }

    /** Calculate a fingerprint that changes when the file content changes. */
    public static String hash(byte[] bytes) {
        // 1. Use the SHA-256 algorithm built into Java.
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
        } catch (NoSuchAlgorithmException impossible) {
            throw new IllegalStateException(impossible);
        }
    }

    /** Store each upload once without using an untrusted filename as a path. */
    public void save(DocumentRecord doc, byte[] bytes) throws IOException {
        // 1. Make a private name with no executable extension.
        Path target = Files.createDirectories(root).resolve(UUID.randomUUID() + ".bin");
        doc.setSha256Hash(hash(bytes));
        // 2. Never overwrite an existing file. Remove incomplete copies on failure.
        Files.createFile(target);
        try {
            Files.write(target, bytes, StandardOpenOption.WRITE);
            if (!target.toFile().setReadOnly()) throw new IOException("Cannot lock attachment");
            doc.setStoragePath(target.toString());
        } catch (IOException failure) {
            Files.deleteIfExists(target);
            throw failure;
        }
    }

    /** Send only verified originals to the download endpoint. */
    public byte[] read(DocumentRecord doc) throws IOException {
        // 1. Read the stored copy and check its fingerprint before returning it.
        byte[] bytes = Files.readAllBytes(Path.of(doc.getStoragePath()));
        if (!hash(bytes).equals(doc.getSha256Hash())) {
            throw new ResponseStatusException(CONFLICT, "Original failed integrity check");
        }
        return bytes;
    }
}
