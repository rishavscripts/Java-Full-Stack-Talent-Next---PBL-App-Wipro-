// Program to find the 2 largest and 2 smallest elements in an array.
import java.util.*;
public class Problem5 {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        Arrays.sort(arr); // sort the array

        System.out.println("Smallest: " + arr[0]);
        System.out.println("Second Smallest: " + arr[1]);
        System.out.println("Largest: " + arr[arr.length - 1]);
        System.out.println("Second Largest: " + arr[arr.length - 2]);
    }
}
