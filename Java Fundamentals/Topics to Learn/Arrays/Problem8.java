import java.util.*;
public class Problem8 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        System.out.println("Enter the size: ");
        int n=sc.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){arr[i]=sc.nextInt();}
        System.out.println(sum(arr,n));
    }
    public static int index(int[] arr,int target){
        for(int i=0;i<arr.length;i++){if(arr[i]==target) return i;}
        return -1;
    }
    public static int sum(int[] arr, int n){
        int pos6=index(arr, 6);
        int pos7=index(arr, 7);
        int sum=0;
        if(pos6<pos7){
            for(int i=0;i<pos6;i++){sum+=arr[i];}
            for(int j=pos7+1;j<n;j++){sum+=arr[j];}
        }
        else{
            for(int i=0;i<n;i++){sum+=arr[i];}
        }
        return sum;
    }
}
