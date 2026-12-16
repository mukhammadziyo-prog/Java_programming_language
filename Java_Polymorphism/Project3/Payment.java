package Java_Polymorphism.Project3;

public class Payment{
    public double amount;

    public Payment(double amount){
        this.amount = amount;
    }

    public void processPayment(){
        System.out.println("To'lov amalga oshirilmoqda: " + amount + "som");
    }

    public void applyDiscount(double discountAmount){
        if(discountAmount > 0 && discountAmount <= amount){
            amount -= discountAmount;
            System.out.println(discountAmount + " so'm chegirma qo'llanildi.\nYangi summa: " + amount);
        } else {
            System.out.println("Noto'g'ri chegirma summa kiritildi.");
        }
    }
    public void applyDiscount(int percentage){
        if(percentage > 0 && percentage <= 100){
            double discount = amount * percentage / 100.0;
            amount -= discount;
            System.out.println(percentage + " % chegirma qollanildi.\nYangi summa: " + amount);
        } else {
            System.out.println("Foiz 1 dan 100 gacha bolishi kerek.");
        }
    }
}
