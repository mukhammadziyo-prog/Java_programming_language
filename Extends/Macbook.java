package Extends;
public class Macbook {
    protected String model;
    protected int capacity;
    protected double price;
    protected boolean isWorking;

    public Macbook(String model , int capacity , double price ,boolean isWorking){
        this.model = model;
        this.capacity = capacity;
        this.price = price;
        this.isWorking = isWorking;
    }

    public void status(){
        if(isWorking){
            System.out.println("Status: Active");
        } else {
            System.out.println("Status: Non-Active");
        }
    }

    public void macbookInfo(){
        System.out.println("\n --- MacBook Info ---");
        System.out.println("Model: " + model);
        System.out.println("Capacity: " + capacity);
        System.out.println("Price: $" + price);
    }

}