package FacadeImplementation.ConcreteFacades;

import HandBook.HandBook;
public class LightningSystem {
    private HandBook handBook;

    public LightningSystem(HandBook handBook){
        this.handBook = handBook;
    }
    public void turnOn(){
        handBook.setLightStatus(true);
    }
    public void turnOff(){
        handBook.setLightStatus(false);
    }

    public String getStatus(){
        return "Lights are " + (handBook.isLightsOn() ? "on" : "off");
    }
}