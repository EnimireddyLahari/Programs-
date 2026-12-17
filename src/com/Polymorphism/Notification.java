package com.Polymorphism;


class Notification1 {
    void sendNotification() {
        System.out.println("Sending notification");
    }
}

class EmailNotification extends Notification1 {
    @Override
    void sendNotification() {
        System.out.println("Sending Email Notification");
    }
}

class SMSNotification extends Notification1 {
    @Override
    void sendNotification() {
        System.out.println("Sending SMS Notification");
    }
}

class WhatsAppNotification extends Notification1 {
    @Override
    void sendNotification() {
        System.out.println("Sending WhatsApp Notification");
    }
}

public class Notification {
    public static void main(String[] args) {
        Notification1 obj;

        obj = new EmailNotification();
        obj.sendNotification();

        obj = new SMSNotification();
        obj.sendNotification();

        obj = new WhatsAppNotification();
        obj.sendNotification();
    }
}

