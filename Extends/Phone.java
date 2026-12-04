package Extends;

public class Phone extends Macbook {
    public Phone(String model , int capacity , double price, boolean isWorking){
        super(model, capacity , price ,  isWorking);
    }

    public void phoneInfo(){
        System.out.println("\n --- Phone Info ---");
        System.out.println("Model: " + model);
        System.out.println("Capacity: " + capacity);
        System.out.println("Price: $" + price);
    }

}
