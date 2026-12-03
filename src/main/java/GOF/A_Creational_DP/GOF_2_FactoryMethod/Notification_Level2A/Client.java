package GOF.A_Creational_DP.GOF_2_FactoryMethod.Notification_Level2A;

interface Notification{
    void sendNotification();
}


class EmailNotification implements Notification{
    private String sender;

    public EmailNotification(String sender) {
        this.sender = sender;
    }

    @Override
    public void sendNotification(){
        System.out.println("Email Sending Message....");
        System.out.println("Override.......");
        System.out.println("Email : "+ sender);
    }
}


class SMSNotification implements Notification{
    private String sender;

    public SMSNotification(String sender) {
        this.sender = sender;
    }

    @Override
    public void sendNotification(){
        System.out.println("SMS Sending Message....");
        System.out.println("Override.......");
        System.out.println("SMS : "+ sender);
    }
}

class NotificationService {
    private Notification notification;

    public NotificationService(Notification notification) {
        this.notification = notification;
    }

    public void sendNotificationToAll(){
        notification.sendNotification();
    }
}


public class Client {
    public static void main(String[] args) {
        Notification notification = new SMSNotification("Aman");
        NotificationService notificationService = new NotificationService(notification);
        notificationService.sendNotificationToAll();

    }
}

