import java.util.*;
public class Problem12 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int[] a={1,2,3};
        int[] b={7,7,7};
        int[] c=middleWay(a, b);
        for(int i:c){System.out.print(i+" ");}
    }
    public static int[] middleWay(int[] a, int[] b){
        int[] result= {a[1],b[1]};
        return result;
    }
}
