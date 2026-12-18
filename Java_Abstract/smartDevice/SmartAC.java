package Java_Abstract.smartDevice;

public class SmartAC extends SmartDevice{

    private int temperature;

    public SmartAC(String deviceName , boolean isOn , int temperature){
        super(deviceName , isOn);
        this.temperature = temperature;
    }

    @Override
    public void operate(){
        if(isOn){
            System.out.println("The air condition is cooling the room to a temperature of " + temperature + "\u00B0C");
        } else {
            System.out.println("Turn on the air condition first");
        }
    }

    @Override
    public double getPowerConsumption(){
        if(isOn){
            return (35 - temperature) * 100.0;
        } else {
            return 0.0;
        }
    }

}