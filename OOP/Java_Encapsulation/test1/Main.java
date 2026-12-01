package Java_Encapsulation.test1;

public class Main {
    public static void main(String[] args){
        DigitalWallet wallet = new DigitalWallet("Muhamamdziyo" , "7777777777777777" , "0909");

        System.out.println("--- 1. Card Holder's Info ---");
        System.out.println("Owner: " + wallet.getOwnerName());
        System.out.println("Card Number: " + wallet.getMaskedNumber());
        System.out.println("Current Balance: " + wallet.getBalance());


        System.out.println("\n --- 2. Deposit ---");
        wallet.deposit(-5000);
        

    }
}
