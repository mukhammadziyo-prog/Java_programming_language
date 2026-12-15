package Java_Polymorphism.Project3;

public class Main{
    public static void main(String[] args){

        // OTA CLASS TIPIDA MASSIV YARATILDI
        Payment [] payments = new Payment[2];

        //MASSIV ELEMENTLARIGA VORIS OBJECTLAR JOYLASHTIRILDI (RUN-TIME POLYMORPHISM)
        payments[0] = new CardPayment(100000 , "8600785655443443");
        payments[1] = new CashPayment(50000);

        // CHEGIRMA QOLLASH( COMPILE - TIME POLYMORPHISM)
        payments[0].applyDiscount(10); // int -> 10% chegirma (100,000 dan 90,000 qoladi)
        payments[1].applyDiscount(5000.0); // double -> 5000.0 so'm chegirma (50,000 dan 45,000 qoladi)

        System.out.println("--------------------------------------");

        // FOR SIKLI ORQALI BARCHA TOLOVLARNI AMALGA OSHIRISH (OVERRIDING)
        for(Payment payment: payments){
            payment.processPayment();
        }

    }
}