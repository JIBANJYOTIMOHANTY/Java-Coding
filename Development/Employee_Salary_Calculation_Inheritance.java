package Development;

class Employee {
    protected int employeeId;
    protected String employeeName;
    protected double basicSalary;

    public Employee(int employeeId, String employeeName, double basicSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
    }

    public double calculateSalary() {
        return basicSalary;
    }

    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

class Developer extends Employee {
    public Developer(int employeeId, String employeeName, double basicSalary) {
        super(employeeId, employeeName, basicSalary);
    }

    @Override
    public double calculateSalary() {
        return basicSalary + (basicSalary * 0.20);
    }
}

class Manager extends Employee {
    public Manager(int employeeId, String employeeName, double basicSalary) {
        super(employeeId, employeeName, basicSalary);
    }

    @Override
    public double calculateSalary() {
        return basicSalary + (basicSalary * 0.30);
    }
}

class Tester extends Employee {
    public Tester(int employeeId, String employeeName, double basicSalary) {
        super(employeeId, employeeName, basicSalary);
    }

    @Override
    public double calculateSalary() {
        return basicSalary + (basicSalary * 0.15);
    }
}

public class Employee_Salary_Calculation_Inheritance {
    public static void main(String[] args) {
        Employee[] employees = {
                new Developer(101, "Rahul", 50000),
                new Manager(102, "Amit", 80000),
                new Tester(103, "Priya", 40000)
        };

        for (Employee employee : employees) {
            employee.displayDetails();
            System.out.println(("--------------------------------"));
        }
    }
}
