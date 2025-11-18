package ConcreteElements;

import Element.SmartDevice;
import Visitor.DeviceVisitor;

public class Heater implements SmartDevice {
    private boolean status;
    private int temperature;
    private String name = "Heater";

    @Override
    public boolean getStatus(){
        return status;
    }
    @Override
    public void turnOn(){
        status = true;
    }
    @Override
    public void turnOff(){
        status = false;
    }

    @Override
    public String getDeviceName(){
        return name;
    }
    @Override
    public void accept(DeviceVisitor visitor){
        visitor.visit(this);
    }

    public void setTemperature(int temp){
        this.temperature = temp;
    }
    public int getTemperature(){
        return temperature;
    }
}
