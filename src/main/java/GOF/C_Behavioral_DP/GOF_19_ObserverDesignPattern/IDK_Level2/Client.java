package GOF.C_Behavioral_DP.GOF_19_ObserverDesignPattern.IDK_Level2;

public class Client {
    public static void main(String[] args) {
        Store store = new Store();
        store.getService().subscribe(new EmailMsgListener("email@gmail.com"));
        store.getService().subscribe(new SMSMsgListener("919876543210"));
        store.newItemPromotion();
    }
}
