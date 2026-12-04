package Extends;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        Macbook macbook1 = new Macbook("Macbook Pro (M6) " , 99 ,2700.0 ,  true);
        Phone phone1 = new Phone("Iphone 18" , 100 , 1550.0 ,false);

        macbook1.macbookInfo();
        macbook1.status();

        phone1.phoneInfo();
        phone1.status();

        scanner.close();
    }

}