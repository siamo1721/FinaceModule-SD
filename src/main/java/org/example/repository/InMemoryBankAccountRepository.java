package org.example.repository;

import org.example.domain.BankAccount;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryBankAccountRepository implements BankAccountRepository{

    private final Map<UUID, BankAccount> storage = new HashMap<>();

    @Override
    public void save(BankAccount bankAccount) {
        storage.put(bankAccount.getId(), bankAccount);
    }

    @Override
    public Optional<BankAccount> findById(UUID id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<BankAccount> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<BankAccount> deleteById(UUID id) {
        return Optional.ofNullable(storage.remove(id));
    }
}
