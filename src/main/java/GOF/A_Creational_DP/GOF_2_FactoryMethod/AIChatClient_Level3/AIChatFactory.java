package GOF.A_Creational_DP.GOF_2_FactoryMethod.AIChatClient_Level3;

public class AIChatFactory {
    public static AIChatClient getAiChatClient(String provider){

        if(provider.equalsIgnoreCase("OpenAI")){
            return new OpenAIChatClient();
        }else if(provider.equalsIgnoreCase("Anthropic")){
            return new AnthropicChatClient();
        }
        throw new RuntimeException("Provider Not Found");
    }
}
