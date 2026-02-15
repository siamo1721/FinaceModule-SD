package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.example.domain.Operation;
import org.example.domain.OperationType;
import org.example.repository.BankAccountRepository;
import org.example.repository.CategoryRepository;
import org.example.repository.OperationRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OperationServiceImpl implements OperationService {

    private final OperationRepository operationRepository;
    private final CategoryRepository categoryRepository;
    private final BankAccountRepository bankAccountRepository;
    private final BankAccountService bankAccountService;


    @Override
    public Operation create(UUID accountId,
                            UUID categoryId,
                            BigDecimal amount,
                            OperationType type,
                            LocalDate date,
                            String description) {

        BankAccount account = bankAccountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        if (category.getType() != type) {
            throw new RuntimeException("Category type mismatch");
        }

        Operation operation = new Operation(
                UUID.randomUUID(),
                type,
                accountId,
                amount,
                date,
                description,
                categoryId
        );

        operationRepository.save(operation);

        account.applyOperation(operation);
        bankAccountRepository.save(account);

        return operation;
    }

    @Override
    public Optional<Operation> getById(UUID id) {
        return Optional.ofNullable(operationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Operation not found")));
    }

    @Override
    public List<Operation> getAll() {
        return operationRepository.findAll();
    }


    @Override
    public void delete(UUID id) {
        Optional<Operation> operation = getById(id);
        operationRepository.deleteById(id);

        bankAccountService.recalculateBalance(operation.get().getBankAccountId());
    }
}