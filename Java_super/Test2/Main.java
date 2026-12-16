package Java_super.Test2;

import javax.print.attribute.standard.PrinterMessageFromOperator;

public class Main {
    public static void main(String[] args){
        Programmer programmer = new Programmer("Kendi" , 2000 , 500);

        programmer.working();
        System.out.println("------------------------------------");
        programmer.info();

    }

}