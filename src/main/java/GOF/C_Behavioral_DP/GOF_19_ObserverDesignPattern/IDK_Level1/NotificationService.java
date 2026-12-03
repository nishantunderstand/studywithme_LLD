package GOF.C_Behavioral_DP.GOF_19_ObserverDesignPattern.IDK_Level1;

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<EmailMsgListener> customers;

    // 1. Default Argument
    public NotificationService() {
        this.customers = new ArrayList<>();
    }

    // 1 : Add Only If It is Absent || Don't Bindily Add to the list
    public void subscribe(EmailMsgListener listener){
        System.out.println("Added to Subscription : "+ listener);
        customers.add(listener);
    }

    public void unsubscribe(EmailMsgListener listener){
        System.out.println("Removed to Subscription : "+ listener);
        customers.remove(listener);
    }

    // 2 : You cannot declare notify , notifyAll. Already Take by Object Class
    public void notifyAllCustomers(){
        System.out.println("Notifying Subscriber : ");
        customers.forEach(listener -> listener.update());
    }
}
