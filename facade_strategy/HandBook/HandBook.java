package HandBook;

public class HandBook {
    private int temperature;
    private int dayTemperature = 22;
    private int nightTemperature = 25;
    private boolean heatingStatus;
    private boolean doorsLocked;
    private boolean securityAlarm;
    private boolean lightStatus;

    //for Heating System
    public int getTemperature() {
        return temperature;
    }
    public void setDayTemperature() {
        temperature = dayTemperature;
    }
    public void setNightTemperature() {
        temperature = nightTemperature;
    }

    public boolean isHeatingOn() {
        return heatingStatus;
    }

    public void setHeatingStatus(boolean status) {
        heatingStatus = status;
    }

    //for Security System
    public boolean isDoorsLocked() {
        return doorsLocked;
    }
    public void setDoorsLocked(boolean status) {
        doorsLocked = status;
    }
    public boolean isSecurityAlarmOn() {
        return securityAlarm;
    }
    public void setSecurityAlarm(boolean status) {
        securityAlarm = status;
    }

    //for LightningSystem
    public boolean isLightsOn() {
        return lightStatus;
    }

    public void setLightStatus(boolean status) {
        lightStatus = status;
    }



}
