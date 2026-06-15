import java.util.ArrayList;

public class ChatHistory {

    private ArrayList<String> history;

    public ChatHistory() {
        history = new ArrayList<>();
    }

    public void addMessage(String message) {
        history.add(message);
    }

    public void displayHistory() {

        if(history.isEmpty()) {
            System.out.println("No chat history available.");
            return;
        }

        System.out.println("\n===== CHAT HISTORY =====");

        for(String msg : history) {
            System.out.println(msg);
        }
    }

    public ArrayList<String> getHistory() {
        return history;
    }
}