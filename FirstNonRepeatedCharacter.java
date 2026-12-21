import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatedCharacter {

    public static void main(String[] args) {

        String input = "swiss";

        // Write your Stream API logic here
        char c = input.chars()
                    .mapToObj(x -> (char) x)
                    .collect(
                        Collectors.groupingBy(
                            Function.identity(),
                            LinkedHashMap::new,
                            Collectors.counting()
                        )
                    )
                    .entrySet()
                    .stream()
                    .filter(x -> x.getValue() == 1)
                    .map(Map.Entry::getKey)
                    .findFirst()
                    .orElse(null);
                    
        System.out.println(c);

    }
}