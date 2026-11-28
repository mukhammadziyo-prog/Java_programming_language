package Extends;

import java.util.Scanner;

class Dog{
    protected String name = "Tim";
    protected int age = 1;
    protected boolean canBark = false;
    protected boolean isSleeping = true;

    void dogBark(){
        if(canBark && age >= 1) {
            System.out.println("Vov Vov");
        } else {
            System.out.println("Your dog is cute but it cannot bark");
        }
    }

    void dogSleep(){
        if(isSleeping) {
            System.out.println(name + " is sleeping now");
        } else {
            System.out.println(name + " is not sleeping he is playing a ball");
        }
    }

    void dogInfo(){
        System.out.println("\n----- My Dog Info -----");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Cat{
   protected String name = "Mosh";
   protected int age = 1;
   protected boolean purr = true;
   protected boolean isSleeping = true;

   void catPurr(){
       System.out.println("She always says Meaaaww Meaaw when you try to pet her");
   }

   void catInfo(){
       System.out.println("\n----- My Cat Info -----");
       System.out.println("Name: " + name);
       System.out.println("Age: " + age);
   }

   void isSleep(){
       if(isSleeping){
           System.out.println(name + " is sleeping now");
       } else {
           System.out.println(name + " is playing with her friend Mouse");
       }
   }
}

public class Mydog extends Dog {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Mydog dog1 = new Mydog();
        Cat cat1 = new Cat();

        System.out.println("-- Welcome To Zoo --");

        while (true) {
            System.out.println("\nWhich pet are you interested in?");
            System.out.println("1. Cat");
            System.out.println("2. Dog");
            System.out.println("0. Exit"); // Dasturdan chiqish imkoniyati
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt(); // Har safar sikl ichida yangi tanlov so'raladi

            switch (choice) {
                case 1 -> {
                    cat1.catInfo();
                    cat1.catPurr();
                    cat1.isSleep();
                }
                case 2 -> {
                    dog1.dogInfo();
                    dog1.dogBark();
                    dog1.dogSleep();
                }
                case 0 -> {
                    System.out.println("Goodbye!");
                    return; // Dasturni to'xtatadi
                }
                default -> System.out.println("Please, enter a valid choice!");
            }
        }
    }
}