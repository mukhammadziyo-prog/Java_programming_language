package Java_super.test1;

public class Car extends Vehicle implements Drivable{
    public Car(String make ,String model , int maxSpeed , boolean isRunning){
        super(make , model , maxSpeed , isRunning);
    }

    @Override
    public void drive(){
        if(isRunning){
            System.out.println("Status: Car is active");
        } else {
            System.out.println("Status: Car is not active");
        }
    }
}