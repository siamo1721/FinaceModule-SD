package org.example.service;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example.domain.BankAccount;
import org.example.domain.Operation;
import org.example.domain.OperationType;
import org.example.repository.BankAccountRepository;
import org.example.repository.OperationRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BankAccountServiceImpl implements BankAccountService {

    private final BankAccountRepository bankAccountRepository;
    private final OperationRepository operationRepository;


    @Override
    public BankAccount create(String name) {
        BankAccount account = new BankAccount(UUID.randomUUID(), name, BigDecimal.ZERO);
        bankAccountRepository.save(account);
        return account;
    }

    @Override
    public BankAccount getById(UUID id) {
        return bankAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    @Override
    public List<BankAccount> getAll() {
        return bankAccountRepository.findAll();
    }

    @Override
    public Optional<BankAccount> delete(UUID id) {
       return bankAccountRepository.deleteById(id);
    }

    @Override
    public void recalculateBalance(UUID accountId) {
        BankAccount account = bankAccountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        List<Operation> operations = operationRepository.findByAccountId(accountId);

        BigDecimal newBalance = operations.stream()
                .map(op -> op.getType() == OperationType.INCOME
                        ? op.getAmount()
                        : op.getAmount().negate())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        account.recalculateBalance(newBalance);

        bankAccountRepository.save(account);
    }

}