import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.DoubleSummaryStatistics;
import java.util.stream.Collectors;

class Employee {

    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }
}

public class DepartmentSalaryStatistics {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Amit", "IT", 50000),
            new Employee(2, "Rahul", "HR", 40000),
            new Employee(3, "Priya", "IT", 70000),
            new Employee(4, "Ankit", "Finance", 45000),
            new Employee(5, "Sneha", "HR", 55000),
            new Employee(6, "Abhijit", "Finance", 80000),
            new Employee(7, "Vikash", "Finance", 60000),
            new Employee(8, "Raj", "IT", 85000),
            new Employee(9, "Neha", "HR", 48000)
        );

        // Write your Stream API logic here
        Map<String, DoubleSummaryStatistics> map = employees.stream()
                                                        .collect(
                                                            Collectors.groupingBy(
                                                                Employee::getDepartment,
                                                                Collectors.summarizingDouble(Employee::getSalary)
                                                            )
                                                        );

        map.forEach(
            (dept, salary) -> {
                System.out.println(dept + "\t ---> " + "Count : " + salary.getCount() + " Total : " + salary.getSum() + " Average : " + salary.getAverage());
            }
        );
    }
}