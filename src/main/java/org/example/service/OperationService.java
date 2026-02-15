package org.example.service;

import org.example.domain.Operation;
import org.example.domain.OperationType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OperationService {

    Operation create(UUID accountId,
                     UUID categoryId,
                     BigDecimal amount,
                     OperationType type,
                     LocalDate date,
                     String description);

    Optional<Operation> getById(UUID id);

    List<Operation> getAll();

    void delete(UUID id);

}