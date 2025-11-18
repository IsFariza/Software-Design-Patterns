package Subject;

import java.util.ArrayList;
import java.util.List;


import Observer.IObserver;
import Utils.ChatHistory;

public class NewsChannel implements ISubject {
    private List<IObserver> users;
    private ChatHistory handbook;

    public NewsChannel(){
        this.users = new ArrayList<>();
        this.handbook = new ChatHistory();
    }

    @Override
    public void registerUser(IObserver user){
        users.add(user);
        String notification = "--- " + user.getName() + " joined the chat ---";
        handbook.addMessageToChatHistory(notification);
        notifyUsers(notification);
    }
    @Override
    public void removeUser(IObserver user){
        users.remove(user);
        String notification = "--- " +user.getName() + " left the chat ---";
        handbook.addMessageToChatHistory(notification);
        notifyUsers(notification);
    }
    @Override
    public void notifyUsers(String notification){
        for(IObserver user : users){
            user.update(notification);
        }
    }

    public void sendGeneralMessage(String message){
        handbook.addMessageToChatHistory(message);
        notifyUsers(message);
    }
    public void printGeneralChat(){
        handbook.printChatHistory();
    }

    public List<IObserver> getUsers(){
        return users;
    }
}
