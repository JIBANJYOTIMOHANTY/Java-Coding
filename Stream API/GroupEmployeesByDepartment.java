import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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

    public int getId() {
        return id;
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
        return name;
    }
}

public class GroupEmployeesByDepartment {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Amit", "IT", 50000),
            new Employee(2, "Rahul", "HR", 40000),
            new Employee(3, "Priya", "IT", 70000),
            new Employee(4, "Ankit", "Finance", 45000),
            new Employee(5, "Sneha", "HR", 55000),
            new Employee(6, "Vikash", "Finance", 60000)
        );

        // Write your Stream API logic here
        Map<String, List<Employee>> map = employees.stream()
                                                .collect(
                                                    Collectors.groupingBy(
                                                        Employee::getDepartment,
                                                        LinkedHashMap::new,
                                                        Collectors.toList()
                                                    )
                                                );
        System.out.println(map);

        Map<String, Double> avgSalary = employees.stream()
                                                    .collect(
                                                        Collectors.groupingBy(   
                                                            Employee::getDepartment,
                                                            Collectors.averagingDouble(Employee::getSalary)
                                                        )
                                                    );
        System.out.println(avgSalary);
    }
}