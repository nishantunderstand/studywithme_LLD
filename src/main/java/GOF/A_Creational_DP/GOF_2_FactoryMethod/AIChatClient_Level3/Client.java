package GOF.A_Creational_DP.GOF_2_FactoryMethod.AIChatClient_Level3;

import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("====== Tuesday, December 1, 2026 8:17:25 PM ======");
        System.out.println("Please Choose your provider");
        String provider = sc.nextLine();

        ChatService service = new ChatService(provider);

        System.out.println("Enter Prompt");
        String prompt = sc.nextLine();
        service.chat(prompt);

    }
}
