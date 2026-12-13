package com.documind;

import java.time.Duration;
import java.nio.file.*;
import java.io.File;
import java.util.stream.Stream;
import java.util.regex.Pattern;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;
import static org.assertj.core.api.Assertions.assertThat;

/** Open the running application in a real browser to check the two public pages. */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("dev")
@org.springframework.test.annotation.DirtiesContext
class DocuMindSeleniumE2ETest {
    @LocalServerPort int port;

    /** Check common installation folders and PATH before asking Selenium for a driver. */
    private boolean browserInstalled() {
        // 1. Check standard Windows and macOS paths, or the path supplied by CI.
        var known = Stream.of(System.getenv("CHROME_BIN"),
                System.getenv("ProgramFiles") + "/Google/Chrome/Application/chrome.exe",
                System.getenv("ProgramFiles(x86)") + "/Google/Chrome/Application/chrome.exe",
                System.getenv("LOCALAPPDATA") + "/Google/Chrome/Application/chrome.exe",
                "/Applications/Google Chrome.app/Contents/MacOS/Google Chrome",
                "/Applications/Chromium.app/Contents/MacOS/Chromium");
        // 2. Linux runners usually make the browser available on PATH.
        var paths = Stream.of(System.getenv("PATH").split(Pattern.quote(File.pathSeparator)))
                .flatMap(dir -> Stream.of("google-chrome", "google-chrome-stable", "chromium",
                        "chromium-browser", "chrome", "chrome.exe").map(name -> dir + "/" + name));
        return Stream.concat(known, paths).filter(p -> p != null && !p.isBlank())
                .map(Path::of).anyMatch(Files::isRegularFile);
    }

    /** Start headless Chrome and skip only if the machine lacks a browser. */
    private ChromeDriver browser() {
        // 1. Use the same options locally and on Linux build agents.
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
        // 2. Fail genuine driver errors when the browser exists.
        Assumptions.assumeTrue(browserInstalled(), "Chrome or Chromium is missing");
        String binary = System.getenv("CHROME_BIN");
        if (binary != null && !binary.isBlank()) options.setBinary(binary);
        return new ChromeDriver(options);
    }

    /** Verify Swagger and the health response without a JWT. */
    @Test
    void publicPages() {
        // 1. Use the random test port so a running developer server cannot affect the test.
        String base = "http://localhost:" + port;
        var driver = browser();
        try {
            driver.get(base + "/swagger-ui/index.html");
            new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.titleContains("Swagger UI"));
            // 2. Read the status from the page Chrome actually received.
            driver.get(base + "/api/health");
            String body = driver.findElement(By.tagName("body")).getText().replaceAll("\\s", "");
            assertThat(body).contains("\"status\":\"UP\"", "documind-nova", "mongodb");
        } finally {
            // 3. Close the driver even when a check fails.
            driver.quit();
        }
    }
}
