package GOF.A_Creational_DP.GOF_2_FactoryMethod.AIChatClient_Level3;

public class ChatService {
    private final AIChatClient chatClient;

    public ChatService(String provider) {
        this.chatClient = AIChatFactory.getAiChatClient(provider);
    }

    public void chat(String prompt){
        chatClient.chat(prompt);
    }
}
