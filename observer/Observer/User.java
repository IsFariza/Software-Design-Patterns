package Observer;

import java.util.ArrayList;
import java.util.List;


public class User implements IObserver {
    private String name;
    private List<String> receivedMessages = new ArrayList<>();

    public User(String name){
        this.name = name;
    }
    @Override
    public String getName(){return name;}


    @Override
    public void update(String notification){
        receivedMessages.add(notification);
    }






}
