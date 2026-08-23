/*
Create a new Class "Calculator" with the following methods.
1. static method powerInt(int num1, int num2)
2. static method poerDouble(double num1, double num2)
3. invoke both methods.
*/
import java.util.*;
class Calculator{
    public static int powerInt(int num1, int num2){
        return (int)Math.pow(num1,num2);
    }
    public static double powerDouble(double num1, double num2){
        return Math.pow(num1, num2);
    }
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n1=2,n2=3;
        double n3=4,n5=8;
        //Calculator cal = new Calculator();

        System.out.println(powerInt(n1, n2));
        System.out.println(powerDouble(n3,n5));
    }
}

