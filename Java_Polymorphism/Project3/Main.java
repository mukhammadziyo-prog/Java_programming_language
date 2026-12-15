package Java_Polymorphism.Project3;

public class Main{
    public static void main(String[] args){
        CardPayment payment = new CardPayment(200000 , "8600123456781234");

        payment.applyDiscount(4);

        payment.processPayment();



    }
}