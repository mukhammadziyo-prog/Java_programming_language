package Java_super.Ecommerce;

public class Product {
    protected String name;
    protected double price;

    public Product(String name , double price){
        this.name = name;
        this.price = price;
    }
    public double getFinalPrice(){
        return price;
    }
    public void printDetails(){
        System.out.println("Product: " + name + ", Price: " + getFinalPrice());
    }
}
