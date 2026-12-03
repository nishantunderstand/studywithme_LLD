package GOF.A_Creational_DP.GOF_2_FactoryMethod.AIChatClient_Level2;

import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Choose your provider");
        String provider = sc.nextLine();
        ChatService service = null;

        // ==========================

        if(provider.equalsIgnoreCase("OpenAI")){
            service =  new ChatService(new OpenAIChatClient());
        }else if(provider.equalsIgnoreCase("Anthropic")){
            service = new ChatService(new AnthropicChatClient());
        }


        System.out.println("Enter Prompt");
        String prompt = sc.nextLine();
        service.chat(prompt);

    }
}
