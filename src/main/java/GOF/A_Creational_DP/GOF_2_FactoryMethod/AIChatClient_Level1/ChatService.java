package GOF.A_Creational_DP.GOF_2_FactoryMethod.AIChatClient_Level1;

public class ChatService {
    private final OpenAIChatClient chatClient = new OpenAIChatClient();

    public void chat(String prompt){
        chatClient.chatComplete(prompt);
    }
}
