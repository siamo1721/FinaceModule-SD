package org.example;

import org.example.command.CommandInvoker;
import org.example.command.CreateOperationCommand;
import org.example.domain.*;
import org.example.dto.CreateOperationRequest;
import org.example.facade.*;
import org.example.importExport.CsvExporter;
import org.example.importExport.CsvImporter;
import org.example.importExport.JsonExporter;
import org.example.importExport.YamlImporter;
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

        AccountFacade   accountFacade   = context.getBean(AccountFacade.class);
        CategoryFacade  categoryFacade  = context.getBean(CategoryFacade.class);
        OperationFacade operationFacade = context.getBean(OperationFacade.class);
        AnalyticsFacade analyticsFacade = context.getBean(AnalyticsFacade.class);
        CommandInvoker  invoker         = context.getBean(CommandInvoker.class);

        System.out.println("\n=== 1. Создание счёта ===");
        BankAccount account = accountFacade.create("Основной счёт");
        System.out.println("Создан счёт: " + account.getNameAccount() + " | ID: " + account.getId());
        System.out.println("Все счета: " + accountFacade.getAll());


        System.out.println("\n=== 2. Создание категорий ===");
        Category salary   = categoryFacade.create("Зарплата", OperationType.INCOME);
        Category cashback = categoryFacade.create("Кэшбэк",   OperationType.INCOME);
        Category cafe     = categoryFacade.create("Кафе",      OperationType.EXPENSE);
        Category health   = categoryFacade.create("Здоровье",  OperationType.EXPENSE);
        System.out.println("Все категории: " + categoryFacade.getAll());

        System.out.println("\n=== 3. Создание операций через Command ===");

        CreateOperationRequest salaryReq = new CreateOperationRequest(
                account.getId(), salary.getId(),
                BigDecimal.valueOf(80_000), OperationType.INCOME,
                LocalDate.now(), "Зарплата за месяц"
        );
        invoker.execute(new CreateOperationCommand(operationFacade, salaryReq));

        CreateOperationRequest cashbackReq = new CreateOperationRequest(
                account.getId(), cashback.getId(),
                BigDecimal.valueOf(1_200), OperationType.INCOME,
                LocalDate.now(), "Кэшбэк по карте"
        );
        invoker.execute(new CreateOperationCommand(operationFacade, cashbackReq));

        CreateOperationRequest cafeReq = new CreateOperationRequest(
                account.getId(), cafe.getId(),
                BigDecimal.valueOf(3_500), OperationType.EXPENSE,
                LocalDate.now(), "Ужин в ресторане"
        );
        Operation cafeOp = operationFacade.create(cafeReq);

        CreateOperationRequest healthReq = new CreateOperationRequest(
                account.getId(), health.getId(),
                BigDecimal.valueOf(5_000), OperationType.EXPENSE,
                LocalDate.now(), "Аптека"
        );
        invoker.execute(new CreateOperationCommand(operationFacade, healthReq));

        System.out.println("Все операции: " + operationFacade.getAll());

        System.out.println("\n=== 4. Аналитика ===");
        BigDecimal diff = analyticsFacade.calculate(
                LocalDate.now().minusMonths(1), LocalDate.now()
        );
        System.out.println("Разница доходов и расходов: " + diff);

        Map<UUID, BigDecimal> incomeByCategory  = analyticsFacade.groupByCategory(OperationType.INCOME);
        Map<UUID, BigDecimal> expenseByCategory = analyticsFacade.groupByCategory(OperationType.EXPENSE);
        System.out.println("Доходы по категориям:  " + incomeByCategory);
        System.out.println("Расходы по категориям: " + expenseByCategory);


        System.out.println("\n=== 5. Удаление расхода (Кафе) ===");
        operationFacade.delete(cafeOp.getId());
        accountFacade.recalculateBalance(account.getId());
        System.out.println("Баланс после удаления расхода (Кафе): "
                + accountFacade.getById(account.getId()).getBalance());


        System.out.println("\n=== 6. Экспорт и импорт данных ===");
        JsonExporter jsonExporter = context.getBean(JsonExporter.class);
        CsvExporter  csvExporter  = context.getBean(CsvExporter.class);
        jsonExporter.exportAll("data/export.json");
        csvExporter.exportAll("data/export.csv");

        CsvImporter  csvImporter  = context.getBean(CsvImporter.class);
        YamlImporter yamlImporter = context.getBean(YamlImporter.class);
        csvImporter.importData("data/import.csv");
        yamlImporter.importData("data/import.yaml");

        System.out.println("\n=== 7. Удаление счёта ===");
        accountFacade.delete(account.getId());
        System.out.println("Счета после удаления: " + accountFacade.getAll());
    }
}

