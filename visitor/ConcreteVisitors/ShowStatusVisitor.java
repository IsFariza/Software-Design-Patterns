package ConcreteVisitors;

import ConcreteElements.Heater;
import ConcreteElements.Lighting;
import ConcreteElements.TV;
import Visitor.DeviceVisitor;


public class ShowStatusVisitor implements DeviceVisitor{

    @Override
    public void visit(Lighting light){
        System.out.println("===LIGHT STATUS===");
        boolean status = light.getStatus();
        int dim = light.getDim();
        if (status){
            System.out.println("Lights are on with dim " + dim + "%");
        } else System.out.println("Lights are off");

    }

    @Override
    public void visit(Heater heater){
        System.out.println("\n===HEATER STATUS===");
        boolean status = heater.getStatus();
        int temperature = heater.getTemperature();
        if (status){
            System.out.println("Heater is on with temperature " + temperature + "C");
        } else System.out.println("Heater is off");

    }

    @Override
    public void visit(TV tv){
        System.out.println("\n===TV STATUS===");
        boolean status = tv.getStatus();
        String channel = tv.getCurrentPlayingChannel();
        if (status){
            System.out.println("TV is on with playing channel \"" + channel + "\"");
        } else System.out.println("TV is off");
    }

}
