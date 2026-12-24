package Extends;
import Extends.MakePhone.Apple;
import Extends.MakePhone.Pocco;
import java.util.Scanner;

public class Main{
    public static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args){

        Macbook macbook1 = new Macbook("MacBook Pro (M6)" , 99 ,2700.0 ,  false , true);
        Phone phone1 = new Phone("iphone 18" , 95 , 1550.0 ,true , false);
        Phone phone2 = new Phone("Iphone 17 Pro" , 100 , 1490 , true , true);
        Phone phone3 = new Phone("Iphone");
        Redmi redmi1 = new Redmi("Redmi Note 17 Pro" , 96 , 400 , true , false);
        Xiaomi xiaomi1 = new Xiaomi("Xiaomi T7 Pro" , 100 , 700 , true , true);

        //MakePhone's class objects

        Pocco pocco1 = new Pocco();
        Apple apple1 = new Apple();

        boolean mainRunning = true;

        while(mainRunning){
            showMainMenu();

        int choice2 = scanner.nextInt();
        scanner.nextLine();

        switch (choice2) {
            case 1:
                boolean isRunning = true;
                while (isRunning) {
                    System.out.println("\n-- Choose your Device --");
                    System.out.println("1. MacBook");
                    System.out.println("2. IPhone");
                    System.out.println("3. Redmi");
                    System.out.println("4. Xiaomi");
                    System.out.println("5. Back to Menu");
                    System.out.println("0. Exit");
                    System.out.print("Enter your choice: ");

                    int choice = scanner.nextInt();
                    scanner.nextLine();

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

                            System.out.println("\n--- SECOND IPHONE ---");

                            phone2.phoneInfo();
                            phone2.status();
                            phone2.deviceStatus();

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

                        case 5:
                            isRunning = false;
                            break;

                        case 0:
                            System.out.println("Exiting... Thank you for visiting MacBro!");
                            System.out.println("Bye Bye!");
                            isRunning = false;
                            mainRunning = false;
                            break;

                        default:
                            System.out.println("Invalid choice, please enter a valid number!");
                    }
                }
                break;

            case 2:
                boolean isMaking = true;
                while (isMaking) {
                    System.out.println("\n --- Make Your Device ---");
                    System.out.println("1. Make Pocco");
                    System.out.println("2. Make Apple");
                    System.out.println("3. Back to Menu");
                    System.out.println("0. Exit");
                    System.out.print("Enter your choice: ");
                    int makeChoice = scanner.nextInt();
                    scanner.nextLine();

                    switch (makeChoice) {
                        case 1:
                            pocco1.enterPhoneInfo();
                            pocco1.poccoShowStatus();
                            pocco1.deviceStatus();
                            break;

                        case 2:
                            apple1.enterAppleinfo();
                            apple1.showAppleInfo();
                            apple1.deviceStatus();
                            break;

                        case 3:
                            isMaking = false;
                            break;

                        case 0:
                            System.out.println("Exiting... Thanks for visiting MacBro!");
                            System.out.println("--- Bye Bye ---");
                            isMaking = false;
                            mainRunning = false;

                            break;
                        default:
                            System.out.println("Invalid choice, please enter valid number");
                    }
                }
                break;

            default:
                System.out.println("Invalid choice exiting program");
            }
        }

scanner.close();

    }
    public static void showMainMenu(){
        System.out.println("\n--- Welcome To MacBro ---");
        System.out.println("1. Buy Phone");
        System.out.println("2. Make Phone");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }
}