package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.domain.Category;
import org.example.domain.OperationType;
import org.example.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public Category create(String name, OperationType type) {
        Category category = new Category(UUID.randomUUID(), name, type);
        categoryRepository.save(category);
        return category;
    }

    @Override
    public Category getById(UUID id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }

    @Override
    public List<Category> getAll() {
        return categoryRepository.findAll();
    }


    @Override
    public void delete(UUID id) {
        categoryRepository.deleteById(id);
    }
}
