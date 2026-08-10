import java.util.*;
public class Problem13 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int[][] arr= new int[2][2];
        int k=0;
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){ arr[i][j]=Integer.parseInt(args[k++]);}
        }
        System.out.println("Given Array: ");
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){ System.out.print(arr[i][j]+" ");}
            System.out.println();
        }
        arr=reverse(arr);
        System.out.println("the reverse of the array: ");
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){ System.out.print(arr[i][j]+" ");}
            System.out.println();
        }
        
    }
   public static int[][] reverse(int[][] arr){
    int n = arr.length;
    int m = arr[0].length;

    int[][] res = new int[n][m];
    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            res[i][j] = arr[n-1-i][m-1-j];
        }
    }
    return res;
}

}
