package org.example;

import org.example.model.Transaction;
import org.example.model.TransactionType;
import org.example.observer.AuditNotificationObserver;
import org.example.observer.EmailNotificationObserver;
import org.example.observer.SmsNotificationObserver;
import org.example.subject.TransactionService;

public class Main {
    public static void main(String[] args) {

        TransactionService transactionService = new TransactionService();
        AuditNotificationObserver auditNotificationObserver = new AuditNotificationObserver(transactionService);
        EmailNotificationObserver emailNotificationObserver = new EmailNotificationObserver(transactionService);
        SmsNotificationObserver smsNotificationObserver = new SmsNotificationObserver(transactionService);

        Transaction transaction = new Transaction("123456789", 1000, TransactionType.DEPOSIT);
        transactionService.processTransaction(transaction);
    }
}