package GOF.A_Creational_DP.GOF_2_FactoryMethod.AIChatClient_Level1;

public class Client {
    public static void main(String[] args) {
        ChatService service = new ChatService();
        service.chat("Hello");
    }
}
