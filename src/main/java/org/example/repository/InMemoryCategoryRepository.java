package org.example.repository;

import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryCategoryRepository implements CategoryRepository {
    private final Map<UUID, Category> storage = new HashMap<>();

    @Override
    public void save(Category category) {
        storage.put(category.getId(), category);
    }

    @Override
    public Optional<Category> findById(UUID id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Category> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<Category> deleteById(UUID id) {
        return Optional.ofNullable(storage.remove(id));
    }
}
