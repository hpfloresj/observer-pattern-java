package org.example.subject;

import org.example.model.Transaction;
import org.example.observer.Observer;

public interface Subject {

    void registerObserver(Observer observer);

    void removeObserver(Observer observer);

    void notifyObservers(Transaction transaction);
}
