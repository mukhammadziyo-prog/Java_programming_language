package Java_InnerClass.Test1;


class Outer {
    int num1 = 20;

    Inner innerForOuter = new Inner();

    public void showMultiResult(){
        int result = num1 * innerForOuter.num2;
        System.out.println("The result: " + result);
    }
    int multiResult =  num1* innerForOuter.num2;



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

        outer.showMultiResult();
        inner.showSum();
    }
}