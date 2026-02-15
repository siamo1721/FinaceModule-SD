package org.example.repository;

import org.example.domain.Operation;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class InMemoryOperationRepository implements OperationRepository {

    private final Map<UUID, Operation> storage = new HashMap<>();

    @Override
    public void save(Operation operation) {
        storage.put(operation.getId(), operation);
    }

    @Override
    public Optional<Operation> findById(UUID id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Operation> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(UUID id) {
        storage.remove(id);
    }
    @Override
    public List<Operation> findByAccountId(UUID accountId) {
        return storage.values().stream()
                .filter(op -> op.getBankAccountId().equals(accountId))
                .collect(Collectors.toList());
    }
}
