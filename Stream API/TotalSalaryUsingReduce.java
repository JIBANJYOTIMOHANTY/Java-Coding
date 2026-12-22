import java.util.Arrays;
import java.util.List;

class Employee {

    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }
}

public class TotalSalaryUsingReduce {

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
        double total = employees.stream()
                            .map(Employee::getSalary)
                            .reduce(0.0, Double::sum);
        System.out.println(total);
    }
}