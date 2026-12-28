package com.customer.main;


public class SmsNotifier implements Notifier {

    @Override
    public void send(String message) {

        Notifier.validateMessage(message);

        System.out.println("SMS sent: " + message);
    }
}

