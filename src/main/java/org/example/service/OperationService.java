package org.example.service;

import org.example.domain.Operation;
import org.example.dto.CreateOperationRequest;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OperationService {

    Operation create(CreateOperationRequest createOperationRequest);

    Optional<Operation> getById(UUID id);

    List<Operation> getAll();

    void delete(UUID id);

}