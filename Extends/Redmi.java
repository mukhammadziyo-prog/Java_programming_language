package Extends;

public class Redmi extends Macbook{

    public Redmi(String model , int capacity , double price , boolean isWorking){
        super(model , capacity , price , isWorking);
    }

    public void redmiInfo() {
        super.macbookInfo();
    }
}
