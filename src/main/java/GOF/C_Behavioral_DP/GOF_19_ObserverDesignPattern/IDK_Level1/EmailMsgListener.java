package GOF.C_Behavioral_DP.GOF_19_ObserverDesignPattern.IDK_Level1;

public class EmailMsgListener {
    private final String email;

    public EmailMsgListener(String email) {
        this.email = email;
    }

    public void update(){
        // Actuall Send the Email
    }

    @Override
    public String toString() {
        return "EmailMsgListener{" +
                "email='" + email + '\'' +
                '}';
    }
}
