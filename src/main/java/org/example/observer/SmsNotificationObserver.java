package org.example.observer;

import org.example.model.Transaction;
import org.example.subject.Subject;

public class SmsNotificationObserver implements Observer {

    public SmsNotificationObserver(Subject subject) {
        subject.registerObserver(this);
    }

    @Override
    public void notify(Transaction transaction) {
        System.out.println("SMS Notification: Transaction " + transaction.getAccountNumber() + " is " + transaction.getStatus());
    }
}
