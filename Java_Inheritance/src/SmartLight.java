package Java_Inheritance.src;

public class SmartLight extends SmartDevice {
    private int brightness;

    public SmartLight(String deviceName , int brightness){
        super(deviceName);

        if(brightness >= 0 && brightness <= 0){
            this.brightness = brightness;
        } else {
            this.brightness = 50;
        }
    }

    public void setBrightness(int level){
    }

@Override
    public void turnOn(){
    System.out.println("Brightness level " + brightness + "%" );
    }
}