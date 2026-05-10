import java.util.*;

public class Chatbot2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("=== Customer Support Chatbot ===");
        System.out.println("Type 'exit' or 'thanks' to end.\n");

        while (true) {
            System.out.print("You: ");
            String input = sc.nextLine().toLowerCase();

            // Exit
            if (input.contains("exit") || input.contains("thanks") || input.contains("thank you")) {
                System.out.println("Bot: Thank you for contacting us! Have a great day 😊");
                break;
            }

            // Greeting
            else if (input.contains("hi") || input.contains("hello") || input.contains("hey")) {
                String[] replies = {
                    "Hello! How can I assist you today?",
                    "Hi there! What can I help you with?",
                    "Hey! Need any help with our services?"
                };
                System.out.println("Bot: " + replies[rand.nextInt(replies.length)]);
            }

            // Product queries
            else if (input.contains("product") || input.contains("item")) {
                System.out.println("Bot: We offer smartphones, laptops, and accessories.");
            }

            // Price queries
            else if (input.contains("price") || input.contains("cost")) {
                System.out.println("Bot: Prices start from ₹5000 and vary by product.");
            }

            // Service queries
            else if (input.contains("service") || input.contains("support")) {
                System.out.println("Bot: We provide 1-year warranty and 24/7 customer support.");
            }

            // Delivery queries
            else if (input.contains("delivery") || input.contains("shipping")) {
                System.out.println("Bot: Delivery usually takes 3–5 working days.");
            }

            // Complaint
            else if (input.contains("problem") || input.contains("issue") || input.contains("complaint")) {
                System.out.println("Bot: Sorry for the inconvenience. Please contact support at support@email.com.");
            }

            // Default
            else {
                System.out.println("Bot: I'm not sure I understand. Please ask about product, price, service, or delivery.");
            }
        }

        sc.close();
    }
}