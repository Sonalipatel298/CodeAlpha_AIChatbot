import java.util.Scanner;

public class AIChatbot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String botName = "AlphaBot";

        System.out.println("=============================================");
        System.out.println("     Welcome to CodeAlpha AI Chatbot         ");
        System.out.println("=============================================");
        System.out.println("Hi! I am " + botName + ". Let's chat!");
        System.out.println("(Type 'exit' or 'bye' to close the chatbot)");
        System.out.println("---------------------------------------------");

        while (true) {
            System.out.print("\nYou: ");
            String userInput = scanner.nextLine();
            String message = userInput.toLowerCase().trim();

            if (message.equals("exit") || message.equals("bye")) {
                System.out.println(botName + ": Goodbye! Have a great day ahead!");
                break; 
            } 
            else if (message.contains("hello") || message.contains("hi") || message.contains("hey")) {
                System.out.println(botName + ": Hello! How can I help you today?");
            } 
            else if (message.contains("how are you")) {
                System.out.println(botName + ": I'm doing great, thank you for asking! How about you?");
            } 
            else if (message.contains("what is your name")) {
                System.out.println(botName + ": My name is " + botName + ", your virtual assistant.");
            } 
            else if (message.contains("who created you") || message.contains("made you")) {
                System.out.println(botName + ": I was created as a Java internship project for CodeAlpha!");
            } 
            else if (message.contains("help")) {
                System.out.println(botName + ": Sure! You can ask me about my name, who created me, or just say hello.");
            } 
            else {
                System.out.println(botName + ": I'm sorry, I am a simple rule-based AI. I didn't quite understand that. Could you please rephrase?");
            }
        }

        scanner.close();
    }
}