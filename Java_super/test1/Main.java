package Java_super.test1;

public class Main{
    public static void main(String[]args){
        Car car = new Car("Ford" , "Mustang" , 290 , true);

        car.showCarInfo();
        car.drive();
    }
}