import java.util.HashMap;

public class KnowledgeBase {

    private HashMap<String, String> responses;

    public KnowledgeBase() {

        responses = new HashMap<>();

        responses.put("hello", "Hello! How can I assist you today?");
        responses.put("hi", "Hi! Nice to meet you.");
        responses.put("java", "Java is a high-level object-oriented programming language.");
        responses.put("oop", "OOP stands for Object-Oriented Programming.");
        responses.put("class", "A class is a blueprint for creating objects.");
        responses.put("object", "An object is an instance of a class.");
        responses.put("arraylist", "ArrayList is a dynamic array implementation in Java.");
        responses.put("file", "File handling allows reading and writing data to files.");
        responses.put("internship", "Internships provide practical industry experience.");
        responses.put("stock", "A stock represents ownership in a company.");
        responses.put("hotel", "A hotel reservation system manages room bookings.");
        responses.put("student", "Student management systems help track student records.");
        responses.put("bye", "Goodbye! Have a great day.");
    }

    public String findResponse(String userInput) {

        userInput = userInput.toLowerCase();

        for(String keyword : responses.keySet()) {

            if(userInput.contains(keyword)) {
                return responses.get(keyword);
            }
        }

        return "Sorry, I don't understand that. Please try another question.";
    }
}