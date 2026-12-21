import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EvenNumbersUsingStream {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
            10, 15, 20, 25, 30, 35, 40, 45
        );

        // Write your Stream API logic here
        List<Integer> evenNumbers = numbers.stream()
                .filter(x -> x % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("Even Numbers: " + evenNumbers);

    }
}