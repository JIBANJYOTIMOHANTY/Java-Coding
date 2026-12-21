import java.util.Arrays;
import java.util.List;

public class CountStringsByLength {

    public static void main(String[] args) {

        List<String> names = Arrays.asList(
            "Java", "Spring", "Hibernate",
            "Python", "Go", "Microservices",
            "Angular"
        );

        // Write your Stream API logic here
        long count = names.stream()
                        .filter(x -> x.length() > 5)
                        .count();
        System.out.println("Count : "+ count);
    }
}