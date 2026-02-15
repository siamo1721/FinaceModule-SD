package org.example.service;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example.domain.Operation;
import org.example.domain.OperationType;
import org.example.repository.OperationRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AnalyticsService {

    private final OperationRepository operationRepository;

    public BigDecimal calculateIncomeMinusExpense(LocalDate from, LocalDate to) {
        return operationRepository.findAll().stream()
                .filter(op -> !op.getDate().isBefore(from) && !op.getDate().isAfter(to))
                .map(op -> op.getType() == OperationType.INCOME ? op.getAmount() : op.getAmount().negate())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<UUID, BigDecimal> groupByCategory(OperationType type) {
        return operationRepository.findAll().stream()
                .filter(op -> op.getType() == type)
                .collect(Collectors.groupingBy(Operation::getCategoryId,
                        Collectors.mapping(Operation::getAmount,
                                Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))));
    }
}
