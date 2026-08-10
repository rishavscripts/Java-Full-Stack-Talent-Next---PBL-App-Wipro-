import java.util.*;
public class Problem9 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n=sc.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){arr[i]=sc.nextInt();}
        ArrayList<Integer> list = new ArrayList<>();
        for(int i:arr){
            if(i!=10){list.add(i);}
        }   
        int list_size=list.size();
        for(int i=0;i<list_size;i++){
            arr[i]=list.get(i);
        }
        for(int i=list_size;i<n;i++){arr[i]=0;}
        //Printing the Array.
        for(int i=0;i<n;i++){System.out.print(arr[i]+" ");}
    }
}
