package Java_Polymorphism.Project3;

public class CardPayment extends Payment{
    private String cardNumber;

    public CardPayment(double amount , String cardNumber){
        super(amount);
        this.cardNumber = cardNumber;
    }
    @Override
    public void processPayment(){
        String lastFourDigits = cardNumber;
        if(cardNumber != null && cardNumber.length() >= 4) {
            lastFourDigits = cardNumber.substring(cardNumber.length() - 4);
        }
        System.out.println("Karta (**** " + lastFourDigits + ") orqali " + amount + " so'm to'landi");
    }
}