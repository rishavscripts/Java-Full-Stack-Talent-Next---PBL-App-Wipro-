import java.util.Scanner;
public class Problem17 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        if(palindrome(num)){System.out.println(num+" is a palindrome.");}
        else{System.out.println(num+" is not a palindrome.");}
    }
    public static boolean palindrome(int n){
        int original=n,rev=0;
        while(n>0){
            rev=rev*10+n%10;
            n/=10;
        }
        return original==rev;
    }
}
