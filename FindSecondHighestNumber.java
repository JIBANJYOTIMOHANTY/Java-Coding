import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FindSecondHighestNumber {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
            10, 25, 30, 45, 50, 50, 40, 45
        );

        // Write your Stream API logic here
        int sNum = numbers.stream()
                        .distinct()
                        .sorted(Comparator.reverseOrder())
                        .skip(1)
                        .findFirst()
                        .orElseThrow();
        System.out.println(sNum);
    }
}