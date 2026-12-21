package Development;

abstract class Employee {
    protected int employeeId;
    protected String employeeName;

    public Employee(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    public abstract double calculateSalary();

    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Monthly Salary: " + calculateSalary());
    }
}

class FullTimeEmployee extends Employee {
    private double basicSalary;
    private double bonus;

    public FullTimeEmployee(int employeeId, String employeeName, double basicSalary, double bonus) {
        super(employeeId, employeeName);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + bonus;
    }
}

class ContractEmployee extends Employee {
    private double salary;
    private int hourlyRate;

    public ContractEmployee(int employeeId, String employeeName, double salary, int hourlyRate) {
        super(employeeId, employeeName);
        this.salary = salary;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return salary * hourlyRate;
    }
}

public class EmployeeManagementSystem {
    public static void main(String[] args) {

        Employee[] employees = {
                new FullTimeEmployee(
                        101, "Rahul", 50000, 5000),

                new ContractEmployee(
                        102, "Amit", 160, 300)
        };

        for (Employee employee : employees) {
            employee.displayDetails();
            System.out.println(".............................................");
        }
    }
}
