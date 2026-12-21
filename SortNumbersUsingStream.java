import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortNumbersUsingStream {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
            50, 10, 40, 20, 60, 30
        );

        // Write your Stream API logic here
        List<Integer> sorted = numbers.stream()
                                    .sorted()
                                    .collect(Collectors.toList());
        System.out.println(sorted);
    }
}
