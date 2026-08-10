import java.util.Scanner;
public class Problem5 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        System.out.println("Enter the character: ");
        char a=sc.next().charAt(0);
        if(a>=48 && a<=57){System.out.println("Digit");}
        else if(a>=65 && a<=90){System.out.println("Alphabet");}
        else if(a>=97 && a<=122){System.out.println("Alphabet");}
        else{System.out.println("Special Character");}
    }
}
