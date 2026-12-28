package com.customer.main;


public class EmailNotifier implements Notifier {

    @Override
    public void send(String message) {

        Notifier.validateMessage(message);

        System.out.println("Email sent: " + message);
    }
}
