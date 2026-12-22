package Extends;

public class Macbook extends Device implements DeviceInfo {
    public Macbook(String model , int capacity , double price , boolean isWorking , boolean isNew){
        super(model , capacity , price , isWorking , isNew);
    }

    public void macbookInfo(){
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