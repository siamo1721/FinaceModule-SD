package org.example.repository;

import org.example.domain.Category;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CategoryRepository {
    void save (Category category);
    Optional<Category> findById(UUID id);
    List<Category> findAll();
    Optional<Category> deleteById(UUID id);
}
