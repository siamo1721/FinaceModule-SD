package org.example.service;

import org.example.domain.Category;
import org.example.domain.OperationType;

import java.util.List;
import java.util.UUID;

public interface CategoryService {

        Category create(String name, OperationType type);

        Category getById(UUID id);

        List<Category> getAll();

        void delete(UUID id);
}
