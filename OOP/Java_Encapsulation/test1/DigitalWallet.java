package Java_Encapsulation.test1;

public class DigitalWallet {
    String ownerName;
    String cardNumber;
    double balance;
    String pinCode;

    public DigitalWallet(String ownerName , String cardNumber , String pinCode){
        this.ownerName = ownerName;
        this.cardNumber = cardNumber;
        this.pinCode = pinCode;
        balance = 0.0;

        if(cardNumber.length() != 16 || pinCode.length() != 4){
            System.out.println("Incorrect! Card number has to be 16 digits and Pin Code has to be 4 digits.");
        }
    }

    public String getOwnerName(){
        return this.ownerName;
    }

    double getBalance(){
        return this.balance;
    }

    public String getMaskedNumber(){
        if(cardNumber == null || cardNumber.length() != 16){
            return "Wrong Card Number";
        }

        String firstfour = cardNumber.substring(0,4);
        String lastFour = cardNumber.substring(12 , 16);

        return firstfour + " **** **** " + lastFour;
    }

    
}
