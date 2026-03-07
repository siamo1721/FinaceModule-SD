package org.example.domain;

import lombok.Data;

import java.util.UUID;

@Data
public class Category {
    private final UUID id;
    private final OperationType type;
    private String name;

    public Category(UUID id, String name, OperationType type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }
}
