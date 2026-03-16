package org.example.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Transaction {
    private String accountNumber;
    private double amount;
    private TransactionType type;
    private TransactionStatus status;

    public Transaction(String accountNumber, double amount, TransactionType type) {
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.type = type;
        this.status = TransactionStatus.STARTING;
        System.out.println("Transaction created: " + type + " of $" + amount + " for account " + accountNumber + ", status: " + status);
    }
}
