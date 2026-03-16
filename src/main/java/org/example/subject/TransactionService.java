package org.example.subject;

import lombok.Getter;
import org.example.model.Transaction;
import org.example.observer.Observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Subject
 */
@Getter
public class TransactionService implements Subject {
    private final List<Observer> observers;

    public TransactionService() {
        this.observers = new ArrayList<>();
    }

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(Transaction transaction) {
        observers.forEach(observer -> observer.notify(transaction));
    }

    public void processTransaction(Transaction transaction) {
        System.out.println("Processing transaction for account: " + transaction.getAccountNumber() + ", status: " + transaction.getStatus());
        notifyObservers(transaction);
    }
}
