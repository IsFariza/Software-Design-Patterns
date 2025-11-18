package Utils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ChatHistory {
    private List<String> chatHistory = new ArrayList<>();

    public void addMessageToChatHistory(String notification){
        chatHistory.add(notification);
    }

    public void printChatHistory(){
        LocalDate currentDate = LocalDate.now();
        System.out.println("Chat history (" + currentDate +"): ");
        for(String message: chatHistory){
            System.out.println(message);
        }
    }
}
