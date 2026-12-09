package Java_Inheritance.src;

public class SmartLight extends SmartDevice {
    private int brightness;

    public SmartLight(String deviceName , int brightness){
        super(deviceName);

        if(brightness >= 0 && brightness <= 100){
            this.brightness = brightness;
        } else {
            this.brightness = 50;
        }
    }

    public void setBrightness(int level){
        if(level >= 0 && level <= 100){
            this.brightness = level;
            System.out.println(deviceName + " brightness set to " + level + "%");
        }
    }

@Override
    public void turnOn(){
        super.turnOn();
    System.out.println("Brightness level " + brightness + "%" );
    }
}