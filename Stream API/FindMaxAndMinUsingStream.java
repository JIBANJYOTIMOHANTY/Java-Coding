import java.util.Arrays;
import java.util.List;
import java.util.Comparator;

public class FindMaxAndMinUsingStream {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
            45, 12, 89, 23, 67, 5, 100, 34
        );

        // Write your Stream API logic here
        int max = numbers.stream()
                        .max(Comparator.naturalOrder())
                        .orElseThrow();
        int min = numbers.stream()
                        .min(Comparator.naturalOrder())
                        .orElseThrow();
        System.out.println(max + " " + min);
    }
}