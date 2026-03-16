package org.example.observer;

import lombok.Getter;
import org.example.model.Transaction;
import org.example.subject.Subject;

@Getter
public class AuditNotificationObserver implements Observer {

    public AuditNotificationObserver(Subject subject) {
        subject.registerObserver(this);
    }

    @Override
    public void notify(Transaction transaction) {
        System.out.println("Audit log: Transaction status changed to " + transaction.getStatus());

    }
}
