package Java_Abstract.smartDevice;

public class SmartLight extends SmartDevice{
    private int brightness;

    public SmartLight(String deviceName , boolean isOn , int brightness){
        super(deviceName , isOn);
        this.brightness = brightness;
    }

    @Override
    public void operate(){
        if(isOn){
            System.out.println("The light is  " + brightness + "% brightness");
        } else {
            System.out.println("Please turn ON the light first");
        }
    }

    @Override
    public double getPowerConsumption(){
        if(isOn){
            return brightness * 0.15;
        } else {
            return 0.0;
        }
    }


}