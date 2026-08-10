import java.util.Scanner;
public class Problem2 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        System.out.println("Enter the No: ");
        int n=sc.nextInt();
        if(n%2==0){System.out.println("Even");}
        else{System.out.println("Odd");}
    }
}
