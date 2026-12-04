package Extends;

public class Phone extends Macbook {
    public Phone(String model , int capacity , double price, boolean isWorking){
        super(model, capacity , price ,  isWorking);
    }

    public void phoneInfo(){
        super.macbookInfo();
    }

}
