package GOF.A_Creational_DP.GOF_2_FactoryMethod.AIChatClient_Level3;

public class AnthropicChatClient implements AIChatClient {
    @Override
    public void chat(String prompt) {
        System.out.println("Serving Requet via Anthropic : " + prompt);
    }
}
