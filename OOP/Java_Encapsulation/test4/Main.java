package Java_Encapsulation.test4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        Car car1 = new Car();
        System.out.println("/n ---- Make your own Car ----");
        System.out.print("1. What is the name of your Car?: ");
        car1.setMake(scanner.nextLine()); //this is the first way to take an input from user and to pass it directly to the setter method.

        System.out.print("2. What is the model of your Car?: ");
        String newModel = scanner.nextLine();      // this is the second way to take an input and to pass it to the attribute through 2 chains
        car1.setModel(newModel);




        scanner.close();
    }
}