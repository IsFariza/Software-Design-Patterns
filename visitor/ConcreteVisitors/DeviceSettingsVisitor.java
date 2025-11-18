package ConcreteVisitors;

import InputHandler.InputHandler;
import ConcreteElements.Lighting;
import ConcreteElements.Heater;
import ConcreteElements.TV;
import Visitor.DeviceVisitor;

public class DeviceSettingsVisitor implements DeviceVisitor {
    private InputHandler inputHandler;

    public DeviceSettingsVisitor(InputHandler input){
        this.inputHandler = input;
    }


    @Override
    public void visit(Lighting light){
        if(light.getStatus()){
            int dim = inputHandler.getDimPercentage();
            light.setDim(dim);
        }
    }

    @Override
    public void visit(Heater heater){
        if(heater.getStatus()){
            int temperature = inputHandler.getHeatTemperature();
            heater.setTemperature(temperature);
        }

    }

    @Override
    public void visit(TV tv){
        if(tv.getStatus()){
            String channel = inputHandler.getChannelName();
            tv.setCurrentChannel(channel);
        }

    }

}
