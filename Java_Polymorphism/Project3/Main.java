package Java_Polymorphism.Project3;

public class Main{
    public static void main(String[] args){
        Payment payment = new Payment(200000);

        payment.applyDiscount(10);

        payment.applyDiscount(3000.0);


    }
}