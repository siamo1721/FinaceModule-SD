package org.example.mapper;

import org.example.domain.Operation;
import org.example.dto.CreateOperationRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OperationMapper {

    @Mapping(target = "id", expression = "java(java.util.UUID.randomUUID())")
    @Mapping(target = "bankAccountId", source = "accountId")
    Operation toEntity(CreateOperationRequest request);

}