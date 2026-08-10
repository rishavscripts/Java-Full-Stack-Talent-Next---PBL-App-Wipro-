import java.util.*;
public class Problem10 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n=sc.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){arr[i]=sc.nextInt();}
        ArrayList<Integer> even = new ArrayList<>();
        ArrayList<Integer> odd= new ArrayList<>();
        for(int i:arr){
            if(isEven(i)) even.add(i);
            if(isOdd(i)) odd.add(i);
        }
        for(int i=0;i<even.size();i++){arr[i]=even.get(i);}
        for(int i=0;i<odd.size();i++){arr[i+even.size()]=odd.get(i);}
        //Printing
        for(int i=0;i<n;i++){System.out.print(arr[i]+" ");}
    }
    public static boolean isEven(int n){if(n%2==0)return true; else return false;}
    public static boolean isOdd(int n){if(n%2!=0)return true; else return false;}
}
