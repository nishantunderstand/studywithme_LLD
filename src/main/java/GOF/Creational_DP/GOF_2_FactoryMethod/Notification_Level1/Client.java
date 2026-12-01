package GOF.Creational_DP.GOF_2_FactoryMethod.Notification_Level1;

class EmailNotification{
    private String sender;

    public EmailNotification(String sender) {
        this.sender = sender;
    }

    public void sendNotification(){
        System.out.println("Email Sending Message....");
        System.out.println("Email : "+ sender);
    }
}


class SMSNotification{
    private String sender;

    public SMSNotification(String sender) {
        this.sender = sender;
    }

    public void sendNotification(){
        System.out.println("SMS Sending Message....");
        System.out.println("SMS : "+ sender);
    }
}

class NotificationService {
    private EmailNotification emailNotification;

    public NotificationService(EmailNotification emailNotification) {
        this.emailNotification = emailNotification;
    }

    public void sendNotificationToAll(){
        emailNotification.sendNotification();
    }
}




public class Client {
    public static void main(String[] args) {
        EmailNotification emailNotification = new EmailNotification("Aman");
        NotificationService notificationService = new NotificationService(emailNotification);
        notificationService.sendNotificationToAll();

    }
}

// You cannot change Email -> SMS
// Tightely Coupled System.
