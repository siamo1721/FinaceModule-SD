package org.example;

import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.example.domain.Operation;
import org.example.domain.OperationType;
import org.example.service.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(Main.class, args);

        BankAccountService accountService = context.getBean(BankAccountService.class);
        CategoryService categoryService = context.getBean(CategoryService.class);
        OperationService operationService = context.getBean(OperationService.class);
        AnalyticsService analyticsService = context.getBean(AnalyticsService.class);

        BankAccount account = accountService.create("Основной счёт");

        Category salary = categoryService.create("Зарплата", OperationType.INCOME);
        Category cafe = categoryService.create("Кафе", OperationType.EXPENSE);
        Category health = categoryService.create("Здоровье", OperationType.EXPENSE);
        Category cashback = categoryService.create("Кэшбэк", OperationType.INCOME);

        Operation op1 = operationService.create(account.getId(), salary.getId(), new BigDecimal("50000"),
                OperationType.INCOME, LocalDate.now(), "Зарплата за февраль");

        Operation op2 = operationService.create(account.getId(), cafe.getId(), new BigDecimal("500"),
                OperationType.EXPENSE, LocalDate.now(), "Кофе");

        Operation op3 = operationService.create(account.getId(), health.getId(), new BigDecimal("2000"),
                OperationType.EXPENSE, LocalDate.now(), "Фитнес");

        Operation op4 = operationService.create(account.getId(), cashback.getId(), new BigDecimal("1000"),
                OperationType.INCOME, LocalDate.now(), "Кэшбэк по карте");

        accountService.recalculateBalance(account.getId());
        System.out.println("Баланс счёта после всех операций: " + account.getBalance());

        BigDecimal diff = analyticsService.calculateIncomeMinusExpense(LocalDate.now().minusMonths(1), LocalDate.now());
        System.out.println("Разница доходов и расходов: " + diff);

        Map<UUID, BigDecimal> incomeByCategory = analyticsService.groupByCategory(OperationType.INCOME);
        Map<UUID, BigDecimal> expenseByCategory = analyticsService.groupByCategory(OperationType.EXPENSE);

        System.out.println("Доходы по категориям: " + incomeByCategory);
        System.out.println("Расходы по категориям: " + expenseByCategory);

        operationService.delete(op2.getId());
        System.out.println("Баланс после удаления расхода (Кафе): " + accountService.getById(account.getId()).getBalance());

        accountService.recalculateBalance(account.getId());
        System.out.println("Финальный баланс после всех операций: " + accountService.getById(account.getId()).getBalance());
    }
}