import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicatesUsingStream {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
            10, 20, 10, 30, 40, 20, 50, 30, 60
        );

        // Write your Stream API logic here
        List<Integer> unique = numbers.stream()
                                    .distinct()
                                    .collect(Collectors.toList());
        System.out.println(unique);

    }
}