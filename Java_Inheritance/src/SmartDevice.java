package Java_Inheritance.src;

public class SmartDevice {
    protected String deviceName;
    protected boolean isOn = false;

    public SmartDevice(String deviceName) {
        this.deviceName = deviceName;
    }

    public void turnOn(){
        isOn = true;
        System.out.println(deviceName + " is On");
    }
    public void turnOff(){
        isOn = false;
        System.out.println(deviceName + " is Off");
    }
    public void status(){
        if(isOn){
            System.out.println(deviceName + " is ON");
        } else {
            System.out.println(deviceName + " is OFF");
        }
    }
}
