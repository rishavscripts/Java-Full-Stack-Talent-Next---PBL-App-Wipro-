import java.util.*;
public class Problem4 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
       // String s=sc.next();
       String s="TomCat";
        if(s.length()%2!=0){System.out.println("null");}
        else{System.out.println(s.substring(0, s.length()/2));}
    }
}
