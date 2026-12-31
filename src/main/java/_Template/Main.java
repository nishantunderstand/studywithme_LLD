package _Template;

enum NotificationType{
    EMAIL,
    SMS
}

interface Notification{
    void send();
}

class EmailNotification implements Notification{
    @Override
    public void send() {
        System.out.println("Email Notifiaction 2026-1");
    }
}

class SMSNotification implements Notification{
    @Override
    public void send() {
        System.out.println("SMS Notifiaction 2026-1");
    }
}

class NotificationFactory{
    public static Notification getNotification(NotificationType type){
        return switch(type){
            case EMAIL -> new EmailNotification();
            case SMS -> new SMSNotification();
            default -> throw new IllegalArgumentException("Invalid Notification Type"+type);
        };
    }
}

public class Main {
    public static void main(String[] args) {
        Notification notification = NotificationFactory.getNotification(NotificationType.EMAIL);
        notification.send();
    }
}
