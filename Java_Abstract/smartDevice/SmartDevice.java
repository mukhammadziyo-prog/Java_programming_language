package Java_Abstract.smartDevice;

public abstract class SmartDevice{

    protected String deviceName;
    protected boolean isOn;

    public SmartDevice(String deviceName , boolean isOn){
        this.deviceName = deviceName;
        this.isOn = false;
    }

    public void turnOn(){
        isOn = true;
        System.out.println(deviceName + " is ON");
    }
    public void turnOff(){
        isOn = false;
        System.out.println(deviceName + " is OFF");
    }

    abstract void operate();

    abstract double getPowerConsumption();
}