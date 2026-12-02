package Java_Encapsulation.test4;

import javax.swing.plaf.IconUIResource;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Car car1 = new Car();

        while (true) {
            System.out.println("\n ---- Make your own Car ----");
            System.out.print("1. What is the name of your Car?: ");
            car1.setMake(scanner.nextLine()); //this is the first way to take an input from user and to pass it directly to the setter method.

            System.out.print("2. What is the model of your Car?: ");
            String newModel = scanner.nextLine();      // this is the second way to take an input and to pass it to the attribute through 2 chains
            car1.setModel(newModel);

            System.out.print("3. The year of Manufacture: ");
            car1.setYear(scanner.nextInt());

            System.out.print("4. What is the price of Car: ");
            double newPrice = scanner.nextDouble();
            scanner.nextLine();

            if (newPrice < 0) {
                System.out.println("The price can't be negative!\n");
                continue;
            } else {
                car1.setPrice(newPrice);
            }
            car1.CarInfo();

            System.out.print("Do you want create another Car? (Yes/No): ");
            String choice = scanner.nextLine();
            if (choice.equalsIgnoreCase("No")) {
                break;
            }
        }
        scanner.close();
        System.out.println("--- Program Finished ---");
    }
}