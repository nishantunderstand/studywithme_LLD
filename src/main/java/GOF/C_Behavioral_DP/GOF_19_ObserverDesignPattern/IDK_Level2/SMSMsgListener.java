package GOF.C_Behavioral_DP.GOF_19_ObserverDesignPattern.IDK_Level2;

public class SMSMsgListener implements EventListener{
    private final String message;

    public SMSMsgListener(String message) {
        this.message = message;
    }

    public void update(){
        System.out.println("Send Email By SMS "+ message);
    }

}
