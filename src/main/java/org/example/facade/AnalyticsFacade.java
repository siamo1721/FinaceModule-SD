package org.example.facade;

import lombok.RequiredArgsConstructor;
import org.example.domain.OperationType;
import org.example.service.AnalyticsService;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class AnalyticsFacade {

    private final AnalyticsService service;

    public BigDecimal calculate(LocalDate from, LocalDate to) {
        return service.calculateIncomeMinusExpense(from, to);
    }

    public Map<UUID, BigDecimal> groupByCategory(OperationType type) {
        return service.groupByCategory(type);
    }
}
