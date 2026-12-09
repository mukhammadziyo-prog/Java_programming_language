package Java_Inheritance.Project1.src;

public class BankAccount {
    protected String accountNumber;
    protected String ownerName;
    protected double balance;

    public BankAccount(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        if (balance > 0) {
            this.balance = balance;
        } else {
            this.balance = 0.0;
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(ownerName + " hisobiga " + amount + " so'm pul qo'shildi.");
            System.out.println("Balance: " + balance);
        } else {
            System.out.println("Noto'g'ri summa kiritildi.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println(ownerName + " hisobidan " + amount + " so'm yechildi.");
            System.out.println("Balance: " + balance);
        } else {
            System.out.println("Mablag' yetarli emas yoki noto'g'ri summa.");
        }
    }

    public void displayInfo() {
        System.out.println("--- Account Info ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Current balance: " + balance);
    }
}
