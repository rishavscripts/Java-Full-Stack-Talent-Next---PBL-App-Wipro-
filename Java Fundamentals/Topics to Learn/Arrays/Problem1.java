
public class Problem1 {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        int sum = 0;
        double avg=0;
        for (int number : numbers) {
            sum += number;
        }
        avg=sum/numbers.length;
        System.out.println("The sum of the array elements is: " + sum);
        System.out.println("The average of the array elements is: " + avg);
    }
}
