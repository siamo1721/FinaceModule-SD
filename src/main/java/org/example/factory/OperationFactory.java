package org.example.factory;

import org.example.domain.Operation;
import org.example.dto.CreateOperationRequest;

public interface OperationFactory {
    Operation create(CreateOperationRequest createOperationRequest);
}
