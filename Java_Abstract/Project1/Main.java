package Java_Abstract.Project1;

abstract class Vehicle{
     protected String model;
     protected String make;
     protected int year;

     public Vehicle(String make , String model , int year) {
         this.make = make;
         this.model = model;
         this.year = year;
     }

          public void showCarInfo(){
             System.out.println("Make: " + this.make);
             System.out.println("Model: " + this.model);
             System.out.println("Year: " + this.year);
         }

         abstract void startEngine();
}

class Car extends Vehicle {
    private boolean engineStatus;
    private String color;

    public Car(String make, String model, int year, boolean engineStatus , String color) {
        super(make, model, year);
        this.color = color;
        this.engineStatus = engineStatus;

    }

    @Override
    public void showCarInfo(){
        super.showCarInfo();
        System.out.println("Car Color: " + this.color);
    }

    @Override
    public void startEngine(){
        if(engineStatus){
            System.out.println("Engine status: active " );
        } else {
            System.out.println("Engine status: not active" );
        }
    }
}


public class Main {
    public static void main(String[] args){
        Car car1 = new Car("Ford","Mustang" , 2026 , false , "Black" );
        Car car2 = new Car("Bugatti" , "Chiron" , 2022 , true , "White");

        car1.showCarInfo();
        car1.startEngine();

        System.out.println("--------------------------------");

        car2.showCarInfo();
        car2.startEngine();



    }
}