package Extends.MakePhone;

public class Pocco extends MakeDevice{


    public void enterPoccoInfo(){
        super.enterPhoneInfo();
    }


    public void poccoShowStatus(){
        super.showMakePhoneInfo();
    }


    @Override
    public void deviceStatus(){
        if(isWorking) {
            System.out.println("Status: Your Phone is Working");
        } else {
            System.out.println("Status: Your Phone is Not Working");
        }

        if(isNew) {
            System.out.println("Status: Your Phone is New");
        } else {
            System.out.println("Status: Your Phone is Not New");
        }
    }
}
