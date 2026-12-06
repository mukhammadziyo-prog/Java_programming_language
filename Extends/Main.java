package Extends;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        Macbook macbook1 = new Macbook("MacBook Pro (M6)" , 99 ,2700.0 ,  false , true);
        Phone phone1 = new Phone("iphone 18" , 95 , 1550.0 ,true , false);
        Redmi redmi1 = new Redmi("Redmi Note 17 Pro" , 96 , 400 , true , false);
        Xiaomi xiaomi1 = new Xiaomi("Xiaomi T7 Pro" , 100 , 700 , true , true);


        System.out.println("--- Welcome To MacBro ---");

        boolean isRunning = true;
        while(isRunning) {
        System.out.println("\n-- Choose your Device --");
        System.out.println("1. MacBook");
        System.out.println("2. IPhone");
        System.out.println("3. Redmi");
        System.out.println("4. Xiaomi");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");

        int choice = scanner.nextInt();

        switch (choice) {

            case 1:
                macbook1.macbookInfo();
                macbook1.status();
                macbook1.deviceStatus();

                break;

            case 2:
                phone1.phoneInfo();
                phone1.status();
                phone1.deviceStatus();

                break;

            case 3:
                redmi1.redmiInfo();
                redmi1.status();
                redmi1.deviceStatus();

                break;

            case 4:
                xiaomi1.xiaomiInfo();
                xiaomi1.status();
                xiaomi1.deviceStatus();

                break;

            case 0:
                System.out.println("Exiting... Thank you for visiting MacBro!");
                System.out.println("Bye Bye!");
                isRunning = false;
                break;

            default:
                System.out.println("Invalid choice, please enter a valid number!");
            }
        }
        scanner.close();
    }

}