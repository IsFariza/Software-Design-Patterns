package Element;

import Visitor.DeviceVisitor;

public interface SmartDevice {
    void accept(DeviceVisitor visitor);
    String getDeviceName();
    boolean getStatus();
    void turnOn();
    void turnOff();
}
