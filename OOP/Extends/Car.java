package Extends;
class Vehicle {
    protected String brand = "Land Rover";

    void honk(){
        System.out.println("Tut Tut");
    }

}
public class Car extends Vehicle {
    private String model = "Autobiography";
    public static void main(String[] args){
        Car car1 = new Car();

        car1.honk();
        System.out.println(car1.brand + " " + car1.model);
    }
}