package Visitor;
import ConcreteElements.Lighting;
import ConcreteElements.Heater;
import ConcreteElements.TV;
import Element.SmartDevice;

public interface DeviceVisitor {
    void visit(Lighting light);
    void visit(Heater heater);
    void visit(TV tv);

}
