package GOF.C_Behavioral_DP.GOF_19_ObserverDesignPattern.Level1;

import java.util.ArrayList;
import java.util.List;

/**
 * Observer DP
 * Observer
     * EmailNotification
     * PushNotification
     * SMSNotification

 * ObserverRegistry
 * Publisher
 * TaskManager
 */


/**

 Observer (Interface)
 |
 ├── EmailNotification
 ├── SMSNotification
 └── PushNotification

 ObserverRegistry (Interface)
 |
 └── Publisher (Abstract Class)
 |
 └── TaskManager


 */

interface Observer{
    void sendUpdate();
}
class EmailNotification implements Observer{
    @Override
    public void sendUpdate() {
        System.out.println("Sending Notification by Email");
    }

    @Override
    public String toString() {  //  👈👈👈👈👈 When you want to print everything
        return "EmailNotification";
    }
}
class SMSNotification implements Observer{
    @Override
    public void sendUpdate() {
        System.out.println("Sending Notification by SMS");
    }

    @Override
    public String toString() {
        return "SMSNotification";
    }
}
class PushNotification implements Observer{
    @Override
    public void sendUpdate() {
        System.out.println("Sending Notification by PUSH");
    }
    @Override
    public String toString() {
        return "PushNotification";
    }
}

interface ObserverRegistry{
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObserver();
}

abstract class Publisher implements ObserverRegistry{
    protected final List<Observer> obList = new ArrayList<>();

    @Override
    public void addObserver(Observer observer) {
        System.out.println("Adding to Observer : "+observer);
        if(!obList.contains(observer)){
            obList.add(observer);
        }
    }
    @Override
    public void removeObserver(Observer observer) {
        System.out.println("Removing From Observer : "+observer);
        obList.remove(observer);
    }

    @Override
    public void notifyObserver() {
        System.out.println("Notifying All Observer : ");
        obList.forEach(System.out::println);
        for(Observer ob : obList){
            ob.sendUpdate();
        }
    }
}

class TaskManager extends Publisher{
    public void assignTask(){
        System.out.println("Task Assigned Successfully ::=>");
        notifyObserver();
    }
    public void completeTask(){
        System.out.println("Task Completed Successfully :: =>");
        notifyObserver();
    }
}

public class Main {
    public static void main(String[] args) {
        TaskManager tk = new TaskManager();
        Observer email = new EmailNotification();
        Observer sms = new SMSNotification();
        Observer push = new PushNotification();

        tk.addObserver(email);
        tk.addObserver(sms);
        tk.addObserver(push);

        // Trigger Asssign Task
        tk.assignTask();


        // Remover SMS
        tk.removeObserver(sms);

        tk.completeTask();
    }

}
