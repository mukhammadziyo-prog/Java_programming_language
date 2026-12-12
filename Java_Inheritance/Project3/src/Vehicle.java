package Java_Inheritance.Project3.src;


public class Vehicle {
    protected String model;
    protected int speed;
    protected boolean isRunning;


    public void describe(){
        System.out.println("Car model: " + model);
        System.out.println("Car speed: " + speed);
    }
}