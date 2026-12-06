package Extends.MakePhone;

public class MakeDevice {
    private String model;
    private int capacity;
    private double price;
    private boolean isWorking;
    private boolean isNew;

    public MakeDevice(String model , int capacity , double price , boolean isWorking , boolean isNew){
        this.model = model;
        this.capacity = capacity;
        this.price = price;
        this.isWorking = isWorking;
        this.isNew = isNew;
    }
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
}
