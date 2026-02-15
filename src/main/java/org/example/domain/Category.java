package org.example.domain;

import lombok.Data;

import java.util.UUID;

@Data
public class Category {
    private final UUID id;
    private final OperationType type;
    private String name;

    public Category(UUID id, OperationType type) {
        this.id = id;
        this.type = type;
    }
}
