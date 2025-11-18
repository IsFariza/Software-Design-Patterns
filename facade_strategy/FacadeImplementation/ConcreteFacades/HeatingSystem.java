package FacadeImplementation.ConcreteFacades;

import HandBook.HandBook;

public class HeatingSystem {
    private HandBook handBook;

    public HeatingSystem(HandBook handBook){
        this.handBook = handBook;
    }
    public void setDayTemperature(){
        handBook.setDayTemperature();
    }
    public void setNightTemperature(){
        handBook.setNightTemperature();
    }
    public void turnOn(){
        handBook.setHeatingStatus(true);
    }
    public void turnOff(){
        handBook.setHeatingStatus(false);
    }
    public String getStatus(){
        return "Heating system is " + (handBook.isHeatingOn() ? "on":"off") +
                ", Temperature is " + handBook.getTemperature() + "C";
    }
}