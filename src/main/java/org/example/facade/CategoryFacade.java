package org.example.facade;

import lombok.RequiredArgsConstructor;
import org.example.domain.Category;
import org.example.domain.OperationType;
import org.example.service.CategoryService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CategoryFacade {

    private final CategoryService service;

    public Category create(String name, OperationType type) {
        return service.create(name, type);
    }

    public Category getById(UUID id) {
        return service.getById(id);
    }

    public List<Category> getAll() {
        return service.getAll();
    }

    public void delete(UUID id) {
        service.delete(id);
    }

}