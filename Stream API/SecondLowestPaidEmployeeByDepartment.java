import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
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

    @Override
    public String toString() {
        return name + " : " + salary;
    }
}

public class SecondLowestPaidEmployeeByDepartment {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Amit", "IT", 50000),
            new Employee(2, "Rahul", "HR", 40000),
            new Employee(3, "Priya", "IT", 70000),
            new Employee(4, "Ankit", "Finance", 45000),
            new Employee(5, "Sneha", "HR", 55000),
            new Employee(6, "Vikash", "Finance", 60000),
            new Employee(7, "Raj", "IT", 85000),
            new Employee(8, "Neha", "HR", 48000)
        );

        // Write your Stream API logic here
        Map<String, Optional<Employee>> map = employees.stream()
                                                .collect(
                                                    Collectors.groupingBy(
                                                        Employee::getDepartment,
                                                        Collectors.collectingAndThen(
                                                            Collectors.toList(), 
                                                            deptList -> deptList.stream()
                                                                            .sorted(Comparator.comparingDouble(Employee::getSalary))
                                                                            .skip(1)
                                                                            .findFirst()
                                                        )
                                                    )
                                                );

        map.forEach(
            (dept, emp) -> {
                System.out.println(dept + " ----------> " + emp.map(Employee::toString).orElse("N/A"));
            }
        );
    }
}