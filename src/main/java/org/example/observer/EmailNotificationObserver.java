package org.example.observer;

import org.example.model.Transaction;
import org.example.subject.Subject;

public class EmailNotificationObserver implements Observer {

    public EmailNotificationObserver(Subject subject) {
        subject.registerObserver(this);
    }

    @Override
    public void notify(Transaction transaction) {
        System.out.println("Email Notification: Transaction " + transaction.getAccountNumber() + " is " + transaction.getStatus());
    }
}
