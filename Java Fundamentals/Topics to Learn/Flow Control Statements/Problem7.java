import java.util.Scanner;
public class Problem7 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        System.out.println("Enter the character: ");
        char a=sc.next().charAt(0);
        if(a>=97 && a<=122){
            char b=(char)(a-32);
            System.out.println(a+"->"+b);
        }
        else{
            char b=(char)(a+32);
            System.out.println(a+"->"+b);
        }
    }
}
