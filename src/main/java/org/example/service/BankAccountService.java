package org.example.service;

import org.example.domain.BankAccount;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BankAccountService {
    BankAccount create(String name);

    BankAccount getById(UUID id);

    List<BankAccount> getAll();

    void recalculateBalance(UUID accountId);

    Optional<BankAccount> delete(UUID id);
}

