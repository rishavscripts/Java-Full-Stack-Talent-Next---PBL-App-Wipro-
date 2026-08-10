import java.util.Scanner;
public class Problem12 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        if(isPrime(num)) System.out.println(num+" is a prime number.");
        else System.out.println(num+" is not a prime number.");   
    }
    public static boolean isPrime(int n){
        if(n<=1) return false;
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0) return false;
        }
        return true;
    }
}
