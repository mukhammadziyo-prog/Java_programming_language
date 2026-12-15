package Java_Polymorphism.Project3;

public class CashPayment extends Payment{

    public CashPayment(double amount){
        super(amount);
    }

    @Override
    public void processPayment(){
        System.out.println("Naqd pul orqali " + amount + " so'm qabul qilindi.");
    }

}