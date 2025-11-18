import ConcreteElements.TV;
import ConcreteVisitors.DeviceSettingsVisitor;
import ConcreteVisitors.PowerSwitchVisitor;
import ConcreteVisitors.ShowStatusVisitor;
import Element.SmartDevice;
import Visitor.DeviceVisitor;
import ConcreteElements.Lighting;
import ConcreteElements.Heater;
import InputHandler.InputHandler;

import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        List<SmartDevice> devices = new ArrayList<>();
        devices.add(new Lighting());
        devices.add(new Heater());
        devices.add(new TV());

        InputHandler inputData = new InputHandler();

        DeviceVisitor powerSwitchVisitor = new PowerSwitchVisitor(inputData);
        DeviceVisitor settingsVisitor = new DeviceSettingsVisitor(inputData);
        DeviceVisitor showStatusVisitor = new ShowStatusVisitor();

        for (SmartDevice device : devices) {
            device.accept(powerSwitchVisitor);
            device.accept(settingsVisitor);
        }
        for (SmartDevice device : devices) {
            device.accept(showStatusVisitor);
        }
    }
}