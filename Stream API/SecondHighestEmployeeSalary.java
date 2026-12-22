import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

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
}

public class SecondHighestEmployeeSalary {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Amit", 50000),
            new Employee(2, "Rahul", 70000),
            new Employee(3, "Priya", 90000),
            new Employee(4, "Ankit", 60000),
            new Employee(5, "Sneha", 90000),
            new Employee(6, "Vikash", 80000)
        );

        // Write your Stream API logic here
        Optional<Double> secondHighestSalary = employees.stream()
                                                    .map(Employee::getSalary)
                                                    .distinct()
                                                    .sorted(Comparator.reverseOrder())
                                                    .skip(1)
                                                    .findFirst();
        
        secondHighestSalary.ifPresentOrElse(
            salary -> System.out.println("Second Highest Salary : " + salary),
            () -> System.out.println("there must be 2 entries")
        );
    }
}