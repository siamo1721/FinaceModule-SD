package org.example.factory.impl;

import lombok.RequiredArgsConstructor;
import org.example.domain.Operation;
import org.example.dto.CreateOperationRequest;
import org.example.factory.OperationFactory;
import org.example.mapper.OperationMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OperationFactoryImpl implements OperationFactory {

    private final OperationMapper mapper;

    @Override
    public Operation create(CreateOperationRequest createOperationRequest) {
        return mapper.toEntity(createOperationRequest);
    }
}
