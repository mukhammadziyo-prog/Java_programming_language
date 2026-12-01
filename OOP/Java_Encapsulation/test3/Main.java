package Java_Encapsulation.test3;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Car car1 = new Car();

        System.out.print("Enter Car Model: ");
        String newModel = scanner.nextLine();
        car1.setModel(newModel);

        //alternativly we can just do it instead of creating 2 chains

        //System.out.print("Enter Car Model: ");
        //car1.setModel(scanner.nextLine());

        System.out.println("The model is: " + car1.getModel());


        scanner.close();
    }
}