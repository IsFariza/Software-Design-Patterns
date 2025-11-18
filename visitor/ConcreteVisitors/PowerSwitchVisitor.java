package ConcreteVisitors;
import InputHandler.InputHandler;
import Visitor.DeviceVisitor;
import ConcreteElements.Lighting;
import ConcreteElements.Heater;
import ConcreteElements.TV;
public class PowerSwitchVisitor implements DeviceVisitor{
    private InputHandler inputHandler;

    public PowerSwitchVisitor(InputHandler input){
        this.inputHandler = input;
    }
    @Override
    public void visit(Lighting light){
        if(inputHandler.askPowerSwitch(light)){
            light.turnOn();
        } else light.turnOff();
    }
    @Override
    public void visit(Heater heater){
        if(inputHandler.askPowerSwitch(heater)){
            heater.turnOn();
        } else heater.turnOff();
    }
    @Override
    public void visit(TV tv){
        if(inputHandler.askPowerSwitch(tv)){
            tv.turnOn();
        } else tv.turnOff();
    }
}
