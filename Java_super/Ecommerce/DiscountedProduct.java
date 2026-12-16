package Java_super.Ecommerce;

public class DiscountedProduct extends Product {
    private double discountPercent;

    public DiscountedProduct(String name , double price , double discountPercent){
        super(name , price);
        this.discountPercent = discountPercent;
    }

    @Override
    public double getFinalPrice(){
        double originPrice = super.getFinalPrice();
        return originPrice * (1 - discountPercent / 100);

        /*
        YANA HAM QISQAROQ YOZISH UCHUN

        @Override
        public double getFinalPrice() {
        return super.getFinalPrice() * (1 - discountPercent / 100);
}
    */
    }
    @Override
    public void printDetails(){
        super.printDetails();
        System.out.println("Real Price: " + super.price + " Discount: " + discountPercent + "%");

    }
}