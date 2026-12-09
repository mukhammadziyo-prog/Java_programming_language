package Java_Inheritance.Project1.src;

public class MudarabahAccount extends BankAccount {
    private double profitShareRatio;

    public MudarabahAccount(String accountNumber, String ownerName, double balance, double profitShareRatio) {
        super(accountNumber, ownerName, balance);
        this.profitShareRatio = profitShareRatio;
    }

    public void distributeProfit(double totalBusinessProfit) {
        if (totalBusinessProfit > 0) {
            double clientProfit = totalBusinessProfit * profitShareRatio;
            balance += clientProfit; // Faqat mijozning ulushi qo'shiladi
            System.out.println(ownerName + " hisobiga " + clientProfit + " so'm halol foyda qo'shildi.");
            System.out.println("Yangi balans: " + balance);
        } else {
            System.out.println("Foyda mavjud emas.");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Noto'g'ri summa kiritildi.");
            return;
        }
        double serviceFee = amount * 0.01;
        double totalAmount = amount + serviceFee;
        System.out.println("Muddatidan oldin pul yechish uchun 1% xizmat haqi (" + serviceFee + " so'm) hisoblanadi.");
        super.withdraw(totalAmount);
    }
}
