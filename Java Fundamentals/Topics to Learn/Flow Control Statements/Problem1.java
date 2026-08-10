import java.util.Scanner;
public class Problem1 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        program1();
        program2();
    }
    // Program to check number is Positive Negative or Zero.
    public static void program1(){
        System.out.println("Enter the No: ");
        int n=sc.nextInt();
        if(n>0){System.out.println("Positive");}
        else if(n<0){System.out.println("Negative");}
        else{System.out.println("Zero");}
    }
    // Program to check the last digit of the two integers are same or not.
    public static void program2(){
        System.out.println("First No:");
        int first=sc.nextInt();
        System.out.println("First No:");
        int second=sc.nextInt();
        System.out.println(lastDigit(first)==lastDigit(second));
       /*  if(lastDigit(first)==lastDigit(second)){System.out.println("Last digit is same");}
        else{System.out.println("Last digit is not same");}*/
    }
    public static int lastDigit(int n){return n%10;}
}
