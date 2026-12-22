import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class WordFrequencyUsingStream {

    public static void main(String[] args) {

        String sentence = "java spring java microservices spring java";

        // Write your Stream API logic here
        Map<String, Long> map = Arrays.stream(
                                sentence.toLowerCase().split(" ")
                            )
                            .collect(
                                Collectors.groupingBy(
                                    x -> x,
                                    LinkedHashMap::new,
                                    Collectors.counting()
                                )
                            );

        System.out.println(map);
    }
}