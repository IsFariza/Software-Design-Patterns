package ConcreteElements;

import Element.SmartDevice;
import Visitor.DeviceVisitor;

public class Lighting implements SmartDevice {
    private boolean status = false;
    private int dim;
    private String name = "Lights";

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
    public void setDim(int dim){
        this.dim =dim;
    }
    public int getDim(){
        return dim;
    }
}
