package GOF.C_Behavioral_DP.GOF_19_ObserverDesignPattern.IDK_Level1;

public class Client {
    public static void main(String[] args) {
        Store store = new Store();
        NotificationService notificationService = store.getService();

        EmailMsgListener c1 = new EmailMsgListener("abc@gmail.com");
        EmailMsgListener c2 = new EmailMsgListener("abc@gmail.com");
        EmailMsgListener c3 = new EmailMsgListener("abc@gmail.com");
        notificationService.subscribe(c1);
        notificationService.subscribe(c2);
        notificationService.subscribe(c3);
        store.newItemPromotion();
        notificationService.unsubscribe(c1);


        System.out.println("======  ======");

        // store.getService().subscribe(new EmailMsgListener(%22abc@gmail.com%22));
    }
}
