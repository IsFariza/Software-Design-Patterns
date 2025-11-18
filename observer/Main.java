import Observer.IObserver;
import Subject.NewsChannel;
import Observer.User;
import Utils.LoginUtil;

public class Main {
    public static void main(String[] args){
        NewsChannel chat = new NewsChannel();
        User alex = new User("Alex");
        User jay = new User("Jay");
        User alice = new User("Alice");

        chat.registerUser(alex);
        chat.registerUser(jay);
        chat.registerUser(alice);
        chat.printGeneralChat();

        IObserver currentUser = LoginUtil.loginUser(chat);
        if (currentUser == null) {
            System.out.println("Login canceled.");
            return;
        }

        chat.sendGeneralMessage("Good morning students!");
        chat.sendGeneralMessage("Tomorrow the Open Space will be closed due to Forum that happens there.");
        chat.sendGeneralMessage("The distribution of locker keys and passwords will be carried out strictly until October 31, 2025.");
        chat.sendGeneralMessage("ATTENTION! STRICT WARNING! SMOKING IS STRICTLY PROHIBITED in front of the university entrance!");
        chat.sendGeneralMessage("Due to violation of the rules, we remove a student Alex from the group.");
        chat.removeUser(alex);

        System.out.println();
        chat.printGeneralChat();

    }



}
