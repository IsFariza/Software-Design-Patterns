package Subject;

import Observer.IObserver;

public interface ISubject {
    void registerUser(IObserver user);
    void removeUser(IObserver user);
    void notifyUsers(String notification);
}
