package org.example.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.domain.OperationType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateOperationRequest {
    private UUID accountId;
    private UUID categoryId;
    private BigDecimal amount;
    private OperationType type;
    private  LocalDate date;
    private  String description;

}
