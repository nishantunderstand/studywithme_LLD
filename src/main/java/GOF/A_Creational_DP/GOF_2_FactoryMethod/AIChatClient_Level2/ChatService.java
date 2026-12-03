package GOF.A_Creational_DP.GOF_2_FactoryMethod.AIChatClient_Level2;

public class ChatService {
    private final AIChatClient chatClient;

    public ChatService(AIChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public void chat(String prompt){
        chatClient.chat(prompt);
    }
}
