package Java_Inheritance.src;

public class SmartThermostat extends SmartDevice{
    double temperature;

    public SmartThermostat(String deviceName , double temperature){
        super(deviceName);
        this.temperature = temperature;
    }

    public void setTemperature(double temp){
        this.temperature = temp;
        System.out.println(deviceName + " temperature set to " + temp + "C");
    }
}