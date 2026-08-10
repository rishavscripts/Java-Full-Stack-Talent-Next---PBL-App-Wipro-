import java.util.*;
public class Problem3 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        int target=sc.nextInt();
        int index=-1;
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]==target){
                index=i;
                break;
            }
        }
        System.out.println(index);
    }
}
