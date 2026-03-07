package org.example.repository;

import org.example.domain.BankAccount;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BankAccountRepository {
    void save (BankAccount bankAccount);
    Optional<BankAccount> findById(UUID id);
    List<BankAccount> findAll();
    Optional<BankAccount> deleteById(UUID id);
}
