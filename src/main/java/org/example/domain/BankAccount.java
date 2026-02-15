package org.example.domain;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class BankAccount {

    private final UUID id;
    private String nameAccount;
    private BigDecimal balance;

    public BankAccount (UUID id, String nameAccount, BigDecimal balance){
        this.id = id;
        this.nameAccount = nameAccount;
        this.balance = BigDecimal.ZERO;
    }

    public void applyOperation(Operation operation) {
        if (operation.getType() == OperationType.INCOME) {
            balance = balance.add(operation.getAmount());
        } else {
            balance = balance.subtract(operation.getAmount());
        }
    }

    public void recalculateBalance(BigDecimal newBalance) {
        this.balance = newBalance;
    }

}
