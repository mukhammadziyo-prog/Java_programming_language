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
        wallet.deposit(500000);

        System.out.println("\n--- 3. (Withdraw) ---");
        wallet.withdraw(23000 , "0944");
        wallet.withdraw(700000 , "0909");
        wallet.withdraw(300000 , "0909");

        System.out.println("\n --- 4. Change (Pin-Code) ---");
        wallet.changePinCode("7755" , "4444");
        wallet.changePinCode("0909" , "7529");

        wallet.withdraw(10000 , "7529");
    }
}
