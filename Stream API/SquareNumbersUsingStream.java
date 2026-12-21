import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SquareNumbersUsingStream {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
            2, 3, 4, 5, 6, 7
        );

        // Write your Stream API logic here
        List<Integer> list = numbers.stream()
                                    .map(x -> x * x)
                                    .collect(Collectors.toList());
        System.out.println(list);

    }
}