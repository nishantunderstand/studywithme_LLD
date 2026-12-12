package GOF.A_Creational_DP.GOF_2_FactoryMethod.Notification_Level4_InterfaceVersion;

abstract class Notification{
    private String sender;
    abstract void sendNotification();
    public Notification(String sender) {
        this.sender = sender;
    }
    public String getSender() {
        return sender;
    }
}


class EmailNotification extends Notification{
    public EmailNotification(String sender) {
        super(sender);
    }
    @Override
    public void sendNotification(){
        System.out.println("Email Sending Message....");
        System.out.println("Override.......");
        System.out.println("Email : "+ getSender());
    }
}


class SMSNotification extends Notification{
    public SMSNotification(String sender) {
        super(sender);
    }
    @Override
    public void sendNotification(){
        System.out.println("SMS Sending Message....");
        System.out.println("Override.......");
        System.out.println("SMS : "+ getSender());
    }
}

abstract class NotificationFactory{
    abstract Notification createNotification(String sender);
}

class EmailNotificationFactory extends NotificationFactory{
    @Override
    Notification createNotification(String sender) {
        return new EmailNotification(sender);
    }
}

class SMSNotificationFactory extends NotificationFactory{
    @Override
    Notification createNotification(String sender) {
        return new SMSNotification(sender);
    }
}

public class Client {
    public static void main(String[] args) {
        System.out.println("====== Tuesday, December 1, 2026 9:25:00 PM ======");
        NotificationFactory factory = new EmailNotificationFactory();
        Notification notification  = factory.createNotification("Aman");
        notification.sendNotification();
    }
}

