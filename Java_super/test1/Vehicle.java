package Java_super.test1;

public class Vehicle {
    protected String make;
    protected String model;
    protected int maxSpeed;
    protected boolean isRunning;


    public Vehicle(String make, String model, int speed, boolean isRunning) {
        this.make = make;
        this.model = model;
        this.maxSpeed = speed;
        this.isRunning = isRunning;
    }

    public void showCarInfo(){
        System.out.println("Car Make: " + this.make);
        System.out.println("Car Model: " + this.model);
        System.out.println("Car Speed: " + this.maxSpeed);
    }
}

