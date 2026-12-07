package Extends.MakePhone;

import Extends.Main;

public abstract class MakeDevice {
    protected String model;
    protected int capacity;
    protected double price;
    protected boolean isWorking;
    protected boolean isNew;

    public String getModel(){
        return model;
    }
    public void setModel(String model){
        this.model = model;
    }
    public int getCapacity(){
        return capacity;
    }
    public void setCapacity(int capacity){
        this.capacity = capacity;
    }
    public double getPrice(){
        return price;
    }
    public void setPrice(double price){
        this.price = price;
    }
    public boolean isWorking(){
        return isWorking;
    }
    public void setWorking(boolean isWorking){
        this.isWorking = isWorking;
    }
    public boolean isNew(){
        return isNew;
    }
    public void setNew(boolean isNew){
        this.isNew = isNew;
    }

    public void enterPhoneInfo(){
        System.out.print("1. Enter your phone Model: ");
        String model = Main.scanner.nextLine();
        setModel(model);

        System.out.print("2. Enter your phone Capacity: ");
        int capacity = Main.scanner.nextInt();
        setCapacity(capacity);

        System.out.print("3. Enter your budget Price: ");
        double price = Main.scanner.nextDouble();
        setPrice(price);

        System.out.print("4. Is your phone Working?(true/false): ");
        boolean isWorking = Main.scanner.nextBoolean();
        setWorking(isWorking);

        System.out.print("5. Is your phone New?(true/false): ");
        boolean isNew = Main.scanner.nextBoolean();
        setNew(isNew);

        Main.scanner.nextLine();
    }
    public abstract void deviceStatus(); //this method is going to add to the main method after makePhoneInfo

    public void showMakePhoneInfo(){
        System.out.println("\n ---- Your  " + model + "  is Ready ----");
        System.out.println("\n --- Device Info ---");
        System.out.println("Model: " + model);
        System.out.println("Capacity: " + capacity + "%");
        System.out.println("Price: $" + price);
    }

}
