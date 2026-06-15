public class ChatBot {

    private KnowledgeBase knowledgeBase;

    public ChatBot() {
        knowledgeBase = new KnowledgeBase();
    }

    public String getResponse(String input) {
        return knowledgeBase.findResponse(input);
    }
}