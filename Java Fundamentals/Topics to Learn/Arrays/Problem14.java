import java.util.*;;
public class Problem14 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int[][] arr= new int[3][3];
        int k=0;
        int max=0;
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){ 
                arr[i][j]=Integer.parseInt(args[k++]);
                if(arr[i][j]>max){max=arr[i][j];}
            }
        }
        System.out.println("Given Array: ");
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){ System.out.print(arr[i][j]+" ");}
            System.out.println();
        }
        System.out.println("the biggest array in the given array is "+max);
    }
}
