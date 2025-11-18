package Utils;

import Observer.IObserver;
import Observer.User;
import Subject.NewsChannel;

import java.util.Scanner;

public class LoginUtil {
    public static IObserver loginUser(NewsChannel chat){
        System.out.println("Enter your name to log in: ");
        Scanner sc = new Scanner(System.in);
        String userName = sc.nextLine();

        IObserver currentUser = null;
        for(IObserver user : chat.getUsers()){
            if(user.getName().equalsIgnoreCase(userName)) {
                currentUser = user;
                break;
            }
        }
        if(currentUser==null){
            System.out.println("No such user in NewsChannel.");
            System.out.println("Do you want to be added to NewsChannel? [yes/no]");
            String agreement = sc.nextLine();
            if(agreement.equalsIgnoreCase("yes")){
                currentUser = new User(userName);
                chat.registerUser(currentUser);
            }
        }

        return currentUser;
    }
}
