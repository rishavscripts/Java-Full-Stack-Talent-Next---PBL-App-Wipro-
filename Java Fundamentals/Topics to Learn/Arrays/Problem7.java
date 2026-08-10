import java.util.*;
public class Problem7 {
     public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 1, 5};

        // Convert array to Set (removes duplicates automatically)
        Set<Integer> set = new LinkedHashSet<>();
        for (int num : arr) {
            set.add(num);
        }

        // Convert Set back to array
        int[] uniqueArr = set.stream().mapToInt(Integer::intValue).toArray();

        System.out.println("Array without duplicates: " + Arrays.toString(uniqueArr));
    }
}
