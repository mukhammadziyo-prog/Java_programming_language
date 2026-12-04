package Extends;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        Macbook macbook1 = new Macbook("MacBook Pro (M6) " , 99 ,2700.0 ,  false);
        Phone phone1 = new Phone("iphone 18" , 100 , 1550.0 ,false);
        Redmi redmi1 = new Redmi("Redmi Note 17 Pro" , 100 , 400 , true);

        macbook1.macbookInfo();
        macbook1.status();

        phone1.phoneInfo();
        phone1.status();

        redmi1.redmiInfo();
        redmi1.status();

        scanner.close();
    }

}