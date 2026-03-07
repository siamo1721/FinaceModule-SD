package org.example.facade;

import lombok.RequiredArgsConstructor;
import org.example.domain.BankAccount;
import org.example.service.BankAccountService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class AccountFacade {

    private final BankAccountService service;

    public BankAccount create(String name) {
        return service.create(name);
    }

    public BankAccount getById(UUID id) {
        return service.getById(id);
    }

    public List<BankAccount> getAll() {
        return service.getAll();
    }

    public Optional<BankAccount> delete(UUID id) {
        return service.delete(id);
    }

    public void recalculateBalance(UUID accountId) {
        service.recalculateBalance(accountId);
    }

}