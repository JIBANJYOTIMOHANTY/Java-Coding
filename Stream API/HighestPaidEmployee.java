
import java.util.Arrays;
import java.util.List;
import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Collectors;

class Employee {

    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return name + " - " + salary;
    }
}

public class HighestPaidEmployee {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Amit", 50000),
            new Employee(2, "Rahul", 40000),
            new Employee(3, "Priya", 70000),
            new Employee(4, "Ankit", 45000),
            new Employee(5, "Sneha", 55000),
            new Employee(6, "Vikash", 60000),
            new Employee(7, "Raj", 85000)
        );

        // Write your Stream API logic here
        double highestSalary = employees.stream()
                                    .mapToDouble(Employee::getSalary)
                                    .max()
                                    .orElse(0.0);
        System.out.println(highestSalary);

        Optional<Employee> hSalary = employees.stream()
                                    .collect(
                                        Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))
                                    );
        System.out.println(hSalary.map(Employee::toString).orElseThrow());
    }
}
