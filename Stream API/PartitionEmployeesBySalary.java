import java.util.Arrays;
import java.util.List;
import java.util.Map;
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

public class PartitionEmployeesBySalary {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Amit", 50000),
            new Employee(2, "Rahul", 40000),
            new Employee(3, "Priya", 70000),
            new Employee(4, "Ankit", 45000),
            new Employee(5, "Sneha", 55000),
            new Employee(6, "Vikash", 60000)
        );

        // Write your Stream API logic here
        Map<Boolean, List<Employee>> map = employees.stream()
                                                .collect(
                                                    Collectors.partitioningBy(
                                                        emp -> emp.getSalary() >= 55000
                                                    )
                                                );
        System.out.println(map);
    }
}