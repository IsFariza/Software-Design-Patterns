package ConcreteElements;

import Element.SmartDevice;
import Visitor.DeviceVisitor;

public class TV implements SmartDevice {
    private boolean status = false;
    private String currentPlayingChannel;
    private String name = "TV";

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

    public void setCurrentChannel(String channel){
        this.currentPlayingChannel = channel;
    }
    public String getCurrentPlayingChannel(){
        return currentPlayingChannel;
    }

}
