
import java.util.Arrays;
import java.util.List;
import java.util.DoubleSummaryStatistics;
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
}

public class EmployeeSalaryStatistics {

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
        DoubleSummaryStatistics emps = employees.stream()
                                            .collect(
                                                Collectors.summarizingDouble(Employee::getSalary)
                                            );
        System.out.println("Total Salary : " + emps.getSum());
        System.out.println("Average Salary : " + emps.getAverage());
        System.out.println("Highest Salary : " + emps.getMax());
        System.out.println("Minimum Salary : " + emps.getMin());

    }
}
