import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterNamesStartingWithA {

    public static void main(String[] args) {

        List<String> names = Arrays.asList(
            "Amit", "Rahul", "Ankit", "Priya",
            "Arjun", "Vikash", "Ananya", "Rohit"
        );

        List<String> nameWithA = names.stream()
                                    .filter(x -> x.startsWith("A"))
                                    .collect(Collectors.toList());
        System.out.println(nameWithA);

    }
}