package GOF.C_Behavioral_DP.GOF_19_ObserverDesignPattern.IDK_Level2;

public class Store {
    private final NotificationService notificationService;

    public Store() {
        this.notificationService = new NotificationService();
    }

    // 1. Notify All Customer
    public void newItemPromotion(){
        System.out.println("New Promotion");
        notificationService.notifyAllCustomers();
    }

    // 2. Get the instance of that
    public NotificationService getService(){
        System.out.println("Get Promotion");
        return notificationService;
    }
}
