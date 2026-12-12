package Java_Inheritance.Project3.src;


public class Car extends Vehicle {


    @Override
    public void describe(){
        model = "Mustang";
        speed = 230;
        isRunning = true;
        super.describe();
        System.out.println("Car status: " + isRunning);
    }

    public static void main(String[] args){
        Car car = new Car();

        car.describe();

    }
}
