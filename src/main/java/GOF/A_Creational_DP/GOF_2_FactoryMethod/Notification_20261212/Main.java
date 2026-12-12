package GOF.A_Creational_DP.GOF_2_FactoryMethod.Notification_20261212;


interface Notification{
    void send(String message);
}

class EmailNotification implements Notification{
    @Override
    public void send(String message) {
        System.out.println("Sending Email.....");
    }
}


abstract class NotificationFactory{
    abstract Notification createNotification();

    public void sendNotification(String message){
        Notification notification = createNotification();
        // IDK
        // As we know we cannot create Object of Interface
        // How this is Happening here ??

        notification.send(message);
    }
}

public class Main {
}
