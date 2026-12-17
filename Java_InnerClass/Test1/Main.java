package Java_InnerClass.Test1;


class Outer {
    int num1 = 20;

    class Inner{
        int num2 = 30;

        public void showSum(){
            int sum = num1 + num2;
            System.out.println("The Sum:" + sum);
        }
    }
}

public class Main{
    public static void main(String[] args){
        Outer outer = new Outer();
        Outer.Inner inner = outer.new Inner();

        inner.showSum();
    }
}