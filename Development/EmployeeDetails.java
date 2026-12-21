package Development;

public class EmployeeDetails {
    private int employeeId;
    private String employeeName;
    private String department;
    private double basicSalary;

    public EmployeeDetails(int employeeId, String employeeName, String department, double basicSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        setBasicSalary(basicSalary);
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setEmployeeName(String employeeName) {
        if (employeeName == null || employeeName.isBlank()) {
            throw new IllegalArgumentException("EmployeeDetails Name Can't Be Empty.");
        }
        this.employeeName = employeeName;
    }

    public void setDepartment(String department) {
        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException("Department Can't Be Empty.");
        }
        this.department = department;
    }

    public void setBasicSalary(double basicSalary) {
        if (basicSalary < 0) {
            throw new IllegalArgumentException("Salary must be greater than 0.");
        }
        this.basicSalary = basicSalary;
    }

    public double calculateAnnualSalary() {
        return basicSalary * 12;
    }

    public void displayEmployeeDetails() {
        System.out.println("========== EMPLOYEE DETAILS ==========");
        System.out.println("EmployeeDetails ID: " + employeeId);
        System.out.println("EmployeeDetails Name: " + employeeName);
        System.out.println("Department: " + department);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Annual Salary: " + calculateAnnualSalary());
    }

    public static void main(String[] args) {
        EmployeeDetails employee = new EmployeeDetails(
            101,
            "Rahul",
            "Engineering",
            50000
        );

        employee.displayEmployeeDetails();
    }
}