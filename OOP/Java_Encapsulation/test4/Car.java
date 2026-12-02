package Java_Encapsulation.test4;
public class Car {
    private String make;
    private String model;
    private int year;
    private double price;

    public String getMake(){
        return make;
    }
    public void setMake(String newMake){
        this.make = newMake;
    }

    public String getModel(){
        return model;
    }
    public void setModel(String newModel){
        this.model = newModel;
    }

    public int getYear(){
        return year;
    }
    public void setYear(int newYear){
        this.year = newYear;
    }

    public double getPrice(){
            return price;
    }
    public void setPrice(double newPrice){
        this.price = newPrice;
    }

    public void CarInfo(){
        System.out.println("\n --- Car Info ---");
        System.out.println("Make: " + make);
        System.out.println("Model " + model);
        System.out.println("Year: " + year);
        System.out.println("Car Price: " + price);
    }
}
