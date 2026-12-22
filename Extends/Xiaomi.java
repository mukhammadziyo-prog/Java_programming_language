package Extends;

public class Xiaomi extends Device implements DeviceInfo{
    public Xiaomi(String model , int capacity , double price , boolean isWorking , boolean isNew){
        super(model , capacity , price , isWorking , isNew);
    }

    public void xiaomiInfo(){
        super.deviceInfo();

    }

    @Override
    void deviceStatus(){
        if(isNew){
            System.out.println(model + " is New (Never Used Before)");
        } else {
            System.out.println(model + " is Not New (Used Before By Another User)");
        }
    }
}
