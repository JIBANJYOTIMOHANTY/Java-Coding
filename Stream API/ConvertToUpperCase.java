import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ConvertToUpperCase {

    public static void main(String[] args) {

        List<String> names = Arrays.asList(
            "java", "spring boot", "hibernate",
            "microservices", "mysql"
        );

        List<String> uNames = names.stream()
                                .map(x -> x.toUpperCase())
                                .collect(Collectors.toList());
        System.out.println(uNames);

    }
}