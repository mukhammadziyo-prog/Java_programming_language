package Java_Polymorphism.Project2;
// method overloading

class Calculator{
    public int calculate(int a , int b){
        return a + b;
    }
    public int calculate(int a , int b , int c){
        return a + b + c;
    }
    public int calculate(int a , int b , int c , int d){
        return a + b + c + d;
    }
}

public class Main{
    public static void main(String[] args){
        Calculator calc = new Calculator();

        int result1 = calc.calculate(22,44);
        System.out.println("Result 1 : " + result1);

        int result2 = calc.calculate(23,55,35);
        System.out.println("Result 2: " + result2);

        int result3 = calc.calculate(34,77,57,24);
        System.out.println("Result 3: " + result3);
    }
}
