package Java_Interface.Test;

public class Car implements Drivable {

    @Override
    public void drive(){
        System.out.println("The car is on the road");
    }


    // WE CANNOT CREATE ANY METHOD IN THE MAIN METHOD , WE SHOULD CREATE ANY METHODS OUTSIDE OF MAIN METHOD(STRING[]ARGS).

    public static void main(String[] args) {
       Car car = new Car();
       car.drive();
    }
}
