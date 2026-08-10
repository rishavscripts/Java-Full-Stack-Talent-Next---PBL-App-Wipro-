import java.util.*;
public class Problem11 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n = sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){arr[i]=sc.nextInt();}
        System.out.println(check(arr));
    }
    public static boolean check(int[] arr){
        for(int i:arr){
            if(i!=1 && i!=4) return false;
        }
        return true;
    }
}
