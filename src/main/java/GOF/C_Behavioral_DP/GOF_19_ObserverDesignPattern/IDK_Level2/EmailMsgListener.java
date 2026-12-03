package GOF.C_Behavioral_DP.GOF_19_ObserverDesignPattern.IDK_Level2;

public class EmailMsgListener implements EventListener{
    private final String email;

    public EmailMsgListener(String email) {
        this.email = email;
    }

    public void update(){
        System.out.println("Send Email By Email "+ email);
    }

}
