package org.example.repository;

import org.example.domain.Operation;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OperationRepository {
    void save (Operation operation);
    Optional<Operation> findById(UUID id);
    List<Operation> findAll();
    void deleteById(UUID id);
    List<Operation> findByAccountId(UUID accountId);
}
