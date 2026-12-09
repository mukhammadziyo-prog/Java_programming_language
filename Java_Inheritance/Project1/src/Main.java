package Java_Inheritance.Project1.src;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. MUDARABAH HISOBINI SINASH ===");
        MudarabahAccount mudarabah = new MudarabahAccount("UZ001", "Ali", 1_000_000, 0.60);
        mudarabah.displayInfo();

        // Loyihadan 200,000 so'm foyda tushdi (60% ya'ni 120,000 qo'shilishi kerak)
        mudarabah.distributeProfit(200_000);

        // 300,000 so'm yechish (1% xizmat haqi = 3,000 bilan jami 303,000 yechilishi kerak)
        mudarabah.withdraw(300_000);
        mudarabah.displayInfo();

        System.out.println("\n=== 2. WADIAH HISOBINI SINASH ===");
        WadiahAccount wadiah = new WadiahAccount("UZ002", "Vali", 1_000_000, 400_000);
        wadiah.displayInfo();

        // Kunlik limit (400,000) dan ko'p pul yechishga urinish (rad etilishi kerak)
        wadiah.withdraw(500_000);

        // Limit ichida pul yechish (muvaffaqiyatli yechilishi kerak)
        wadiah.withdraw(250_000);
        wadiah.displayInfo();
    }
}
