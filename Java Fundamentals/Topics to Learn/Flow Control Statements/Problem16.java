import java.util.Scanner;
public class Problem16 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.println(reverse(num));
    }
    public static int reverse(int n){
        int rev=0;
        while(n>0){
            rev=rev*10+n%10;
            n/=10;
        }
        return rev;
    }
}
