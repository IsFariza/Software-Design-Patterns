package FacadeImplementation.ConcreteFacades;

import HandBook.HandBook;
public class SecuritySystem {
    private HandBook handBook;

    public SecuritySystem(HandBook handBook){
        this.handBook = handBook;
    }

    public void lockDoors(){
        handBook.setDoorsLocked(true);
    }
    public void unLockDoors(){
        handBook.setDoorsLocked(false);
    }

    public void activateAlarm(){
        handBook.setSecurityAlarm(true);
    }
    public void deactivateAlarm(){
        handBook.setSecurityAlarm(false);
    }
    public String getStatus(){
        return "Guard system is " + (handBook.isSecurityAlarmOn() ? "on" : "off") +
                ", Doors are " + (handBook.isDoorsLocked() ? "locked" : "unlocked");
    }
}
