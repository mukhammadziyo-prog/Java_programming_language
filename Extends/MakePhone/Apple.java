package Extends.MakePhone;

public class Apple extends  MakeDevice{
    public void enterAppleinfo(){
        super.enterPhoneInfo();
    }

    public void showAppleInfo(){
        super.showMakePhoneInfo();
    }

    @Override
    public void deviceStatus(){
        if(isWorking){
            System.out.println("Status: Your Phone is Working");
        } else {
            System.out.println("Status: Your Phone is Not Working");
        }
        if(isNew){
            System.out.println("Status: Your Phone is New");
        } else {
            System.out.println("Your Phone is Not New");
        }
    }
}
