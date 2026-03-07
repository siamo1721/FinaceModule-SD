package org.example.facade;

import lombok.RequiredArgsConstructor;
import org.example.domain.Operation;
import org.example.dto.CreateOperationRequest;
import org.example.service.OperationService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class OperationFacade {

    private final OperationService service;

    public Operation create(CreateOperationRequest operationRequest) {
        return service.create(operationRequest);
    }

    public Optional<Operation> getById(UUID id) {
        return service.getById(id);
    }

    public List<Operation> getAll() {
        return service.getAll();
    }

    public void delete(UUID id) {
        service.delete(id);
    }

}
