import java.io.*;
import java.util.Scanner;

public class AIChatbotApp {

    static Scanner sc = new Scanner(System.in);

    static ChatBot bot = new ChatBot();
    static ChatHistory history = new ChatHistory();

    static final String FILE_NAME = "chat_history.txt";

    public static void main(String[] args) {

        loadHistory();

        while(true) {

            System.out.println("\n===== AI CHATBOT =====");
            System.out.println("1. Start Chat");
            System.out.println("2. View Chat History");
            System.out.println("3. Save & Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:
                    startChat();
                    break;

                case 2:
                    history.displayHistory();
                    break;

                case 3:
                    saveHistory();
                    System.out.println("Chat History Saved!");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    static void startChat() {

        System.out.println("\nType 'bye' to end chat.\n");

        while(true) {

            System.out.print("You: ");
            String userInput = sc.nextLine();

            String response = bot.getResponse(userInput);

            System.out.println("Bot: " + response);

            history.addMessage("You: " + userInput);
            history.addMessage("Bot: " + response);

            if(userInput.equalsIgnoreCase("bye")) {
                break;
            }
        }
    }

    static void saveHistory() {

        try(PrintWriter pw =
                    new PrintWriter(
                            new FileWriter(FILE_NAME))) {

            for(String msg :
                    history.getHistory()) {

                pw.println(msg);
            }

        } catch(Exception e) {
            System.out.println("Error saving history!");
        }
    }

    static void loadHistory() {

        File file = new File(FILE_NAME);

        if(!file.exists()) {
            return;
        }

        try(BufferedReader br =
                    new BufferedReader(
                            new FileReader(file))) {

            String line;

            while((line = br.readLine()) != null) {
                history.addMessage(line);
            }

        } catch(Exception e) {
            System.out.println("Error loading history!");
        }
    }
}