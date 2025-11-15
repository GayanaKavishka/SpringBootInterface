package com.example.demo;

public abstract class AlertService implements Notifier{


    @Override
    public void send(String Message) {
        System.out.println("Sending Email: " + Message);

    }
}
