import java.util.List;

public class SumOfList {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5); // Example list
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        System.out.println("Sum of numbers in the list: " + sum);
    }
}
