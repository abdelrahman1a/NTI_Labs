package org.example;

public class NotificationSeviceImpl implements NotificationService{
    @Override
    public void sendEmail(String to, String message) {
        System.out.println("Sending to " + to + " and message is " + message  );
    }

    @Override
    public void sendSms(String to, String message) {
        System.out.println("Sending to " + to + " and message is " + message  );
    }
}
