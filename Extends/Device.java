package Extends;

public abstract class Device implements DeviceInfo {

    protected String model;
    protected int capacity;
    protected double price;
    protected boolean isWorking;
    protected boolean isNew;

    public Device(String model, int capacity, double price, boolean isWorking, boolean isNew) {
        this.model = model;
        this.capacity = capacity;
        this.price = price;
        this.isWorking = isWorking;
        this.isNew = isNew;
    }

    public void status() {
        if (isWorking) {
            System.out.println("Status: Active");
        } else {
            System.out.println("Status: Non-Active");
        }
    }

    abstract void deviceStatus();

    @Override
    public void deviceInfo() {
        System.out.println("\n --- Device Info ---");
        System.out.println("Model: " + model);
        System.out.println("Capacity: " + capacity + "%");
        System.out.println("Price: $" + price);
    }

}

