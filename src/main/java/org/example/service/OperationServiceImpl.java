package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.example.domain.Operation;
import org.example.dto.CreateOperationRequest;
import org.example.factory.OperationFactory;
import org.example.repository.BankAccountRepository;
import org.example.repository.CategoryRepository;
import org.example.repository.OperationRepository;
import org.springframework.stereotype.Service;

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
    private final OperationFactory factory;



    @Override
    public Operation create(CreateOperationRequest createOperationRequest) {

        BankAccount account = bankAccountRepository.findById(createOperationRequest.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        Category category = categoryRepository.findById(createOperationRequest.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        if (category.getType() != createOperationRequest.getType()) {
            throw new RuntimeException("Category type mismatch");
        }

        Operation operation =
                factory.create(createOperationRequest);

        operationRepository.save(operation);

        account.applyOperation(operation);
        bankAccountRepository.save(account);

        return operation;
    }

    @Override
    public Optional<Operation> getById(UUID id) {
        return operationRepository.findById(id);
    }

    @Override
    public List<Operation> getAll() {
        return operationRepository.findAll();
    }


    @Override
    public void delete(UUID id) {
        Operation operation = getById(id)
                .orElseThrow(() -> new RuntimeException("Operation not found"));
        operationRepository.deleteById(id);

        bankAccountService.recalculateBalance(operation.getBankAccountId());
    }
}