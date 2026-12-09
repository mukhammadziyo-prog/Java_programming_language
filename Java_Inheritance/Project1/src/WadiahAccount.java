package Java_Inheritance.Project1.src;

public class WadiahAccount extends BankAccount {
    private double dailyWithdrawLimit;

    public WadiahAccount(String accountNumber, String ownerName, double balance, double dailyWithdrawLimit) {
        super(accountNumber, ownerName, balance);
        this.dailyWithdrawLimit = dailyWithdrawLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= dailyWithdrawLimit) {
            super.withdraw(amount);
        } else {
            System.out.println("Kunlik yechish limitidan oshib ketdi! Maksimal limit: " + dailyWithdrawLimit + " so'm");
        }
    }
}
