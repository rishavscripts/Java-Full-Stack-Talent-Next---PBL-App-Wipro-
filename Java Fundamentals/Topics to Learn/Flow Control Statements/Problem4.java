import java.util.Scanner;
public class Problem4 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        System.out.println("Enter the two characters: ");
        char a=sc.next().charAt(0);
        char b=sc.next().charAt(0);
        if(a>b){System.out.println(b+","+a);}
        else{System.out.println(a+","+b);}
    }   
}
