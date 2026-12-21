import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.HashMap;
import java.util.List;

public class FindDuplicateCharacters {

    public static void main(String[] args) {

        String input = "programming";

        // Write your Stream API logic here
        List<Character> list = input.chars()
                                .mapToObj(x -> (char) x)
                                .collect(
                                    Collectors.groupingBy(
                                        Function.identity(),
                                        HashMap::new,
                                        Collectors.counting()
                                    )
                                )
                                .entrySet()
                                .stream()
                                .filter(x -> x.getValue() >= 2)
                                .map(Map.Entry::getKey)
                                .toList();
        System.out.println(list);


    }
}