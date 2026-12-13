package com.documind.common;

import org.springframework.data.annotation.*;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.*;
import lombok.*;

/** Group files inside a department and protect its General bucket. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "categories")
@CompoundIndex(def = "{'departmentCode':1,'name':1}", unique = true,
        collation = "{'locale':'en','strength':2}")
public class Category {
    @Id
    private String id;
    private String name;
    @Indexed
    private String departmentCode;
    private boolean protectedBucket;
    private boolean active;
}
