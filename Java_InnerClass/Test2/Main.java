package Java_InnerClass.Test2;


    class BankAccount {
    private String ownerName;
    private double balance;

    public BankAccount(String ownerName, double balance) {
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    // 1. Member Inner Class (Oddiy ichki klass)
    public class Transaction {
        private String type;
        private double amount;

        public Transaction(String type, double amount) {
            this.type = type;
            this.amount = amount;
        }

        public void process() {
            if (type.equalsIgnoreCase("DEPOSIT")) {
                balance += amount; // Tashqi klassning private o'zgaruvchisiga to'g'ridan-to'g'ri murojaat
                System.out.println(ownerName + " hisobiga " + amount + " qo'shildi. Yangi balans: " + balance);
            } else if (type.equalsIgnoreCase("WITHDRAW")) {
                if (balance >= amount) {
                    balance -= amount;
                    System.out.println(ownerName + " hisobidan " + amount + " yechildi. Yangi balans: " + balance);
                } else {
                    System.out.println("Xatolik: " + ownerName + " hisobida mablag' yetarli emas!");
                }
            } else {
                System.out.println("Noma'lum tranzaksiya turi!");
            }
        }
    }

    // 2. Static Nested Class (Statik ichki klass)
    public static class InterestCalculator {
        public static double calculateYearlyInterest(double balance, double rate) {
            return balance * rate / 100;
        }
    }

    // Main metodi orqali sinab ko'rish
    public static void main(String[] args) {
        // 1. Tashqi klass obyektini yaratamiz
        BankAccount account = new BankAccount("Ali Valiyev", 1000.0);

        // 2. Member Inner Class obyektini yaratish (tashqi klass obyekti orqali)
        BankAccount.Transaction deposit = account.new Transaction("DEPOSIT", 500.0);
        deposit.process(); // Natija: 1500.0

        BankAccount.Transaction withdraw = account.new Transaction("WITHDRAW", 200.0);
        withdraw.process(); // Natija: 1300.0

        // Yetarli bo'lmagan mablag'ni yechishga urinish
        BankAccount.Transaction failedWithdraw = account.new Transaction("WITHDRAW", 5000.0);
        failedWithdraw.process();

        // 3. Static Nested Class metodini chaqirish (tashqi klass obyekti shart emas)
        double yearlyInterest = BankAccount.InterestCalculator.calculateYearlyInterest(account.getBalance(), 15.0);
        System.out.println("15% yillik foyda miqdori: " + yearlyInterest);
    }
}
