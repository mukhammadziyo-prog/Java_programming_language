package Java_InnerClass.Test3;

class Bank{

    static class Currency{

        public int exchangeDollarToUzs(int dollar){
            return dollar * 12800;
        }
    }
}
public class Main{
    public static void main(String[] args){
        Bank.Currency currency = new Bank.Currency();
        System.out.println(currency.exchangeDollarToUzs(340));
    }
}