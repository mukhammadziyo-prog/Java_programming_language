package Java_Encapsulation.test1;

public class DigitalWallet {
    private String ownerName;
    private String cardNumber;
    private double balance;
    private String pinCode;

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

    public double getBalance(){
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

    public void setOwnerName(String newName){
        if(newName != null && !newName.trim().isEmpty()){
            this.ownerName = newName;
            System.out.println("Name has been changed successfully");
        } else {
            System.out.println("Incorrect! New name cannot be empty");
        }
    }

    public void changePinCode(String oldPin , String newPin) {
        if(this.pinCode.equals(oldPin) && newPin != null && newPin.length() == 4) {
            this.pinCode = newPin;
            System.out.println("Pin Code has been changed successfully.");
        } else {
            System.out.println("Incorrect! The old Pin Code was wrong or the new Pin Code is not 4 digits");
        }

    }

    public void deposit(double amount){
        if(amount > 0){
            this.balance += amount;
            System.out.println(amount + " SO'M added. The current balance is " + this.balance);
        } else {
            System.out.println("Incorrect! The amount cannot be less than zero");
        }
    }

    public void withdraw(double amount , String enteredPin){
        if(!this.pinCode.equals(enteredPin)) {
            System.out.println("Incorrect Password");
        } else if(amount <= 0){
            System.out.println("Incorrect! The withdraw amount must be more that zero");
        } else if(this.balance < amount){
            System.out.println("Incorrect! Insufficient funds in the account");
        } else {
            this.balance -= amount;
            System.out.println(amount + " SO'M withdrawn. The current balance is " + this.balance);
        }
    }
    
}
