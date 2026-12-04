package Development;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

enum LeaveStatus {
    PENDING,
    APPROVED,
    REJECTED
}

class Employees {
    private int employeeId;
    private String employeeName;
    private String department;

    public Employees(int employeeId, String employeeName, String department) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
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
}

class LeaveRequest {
    private int requestId;
    private int employeeId;
    private int leaveDays;
    private LeaveStatus status;

    public LeaveRequest(int requestId, int employeeId, int leaveDays) {
        this.requestId = requestId;
        this.employeeId = employeeId;
        this.leaveDays = leaveDays;
        this.status = LeaveStatus.PENDING;
    }

    public int getRequestId() {
        return requestId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public int getLeaveDays() {
        return leaveDays;
    }

    public LeaveStatus getStatus() {
        return status;
    }

    public void setStatus(LeaveStatus status) {
        this.status = status;
    }
}

class LeaveManagementService {
    private Map<Integer, Employees> employees = new HashMap<>();
    private List<LeaveRequest> leaveRequests = new ArrayList<>();
    private Set<Integer> requestIds = new HashSet<>();

    public void registerEmployee(Employees employee) {
        int id = employee.getEmployeeId();
        if (employees.containsKey(id)) {
            System.out.println("Employee already exists" + id);
            return;
        }

        employees.put(id, employee);
        System.out.println("Employee registered: " + id);
    }

    public void applyForLeave(LeaveRequest request) {
        if (!employees.containsKey(request.getEmployeeId())) {
            System.out.println("Employee not found: " + request.getEmployeeId());
            return;
        }

        if (request.getLeaveDays() <= 0) {
            System.out.println("Invalid leave days.");
            return;
        }

        if (!requestIds.add(request.getRequestId())) {
            System.out.println("Duplicate request ID: " + request.getRequestId());
            return;
        }

        leaveRequests.add(request);
        System.out.println("Leave request submitted: " + request.getRequestId());
    }

    public void approveLeave(int requestId) {
        LeaveRequest request = findRequest(requestId);

        if (request == null) {
            System.out.println("Request not found: " + requestId);
            return;
        }

        if (request.getStatus() != LeaveStatus.PENDING) {
            System.out.println("Request is already processed: " + requestId);
            return;
        }

        request.setStatus(LeaveStatus.APPROVED);
        System.out.println("Leave approved: " + requestId);
    }

    public void rejectLeave(int requestId) {
        LeaveRequest request = findRequest(requestId);

        if (request == null) {
            System.out.println("Request not found: " + requestId);
            return;
        }

        if (request.getStatus() != LeaveStatus.PENDING) {
            System.out.println("Request is already processed: " + requestId);
            return;
        }

        request.setStatus(LeaveStatus.REJECTED);

        System.out.println("Leave rejected: " + requestId);
    }

    private LeaveRequest findRequest(int requestId) {
        return leaveRequests.stream()
                .filter(request -> request.getRequestId() == requestId)
                .findFirst()
                .orElse(null);
    }

    public void displayPendingRequests() {
        System.out.println("\n--- Pending Leave Requests ---");

        leaveRequests.stream()
                .filter(request -> request.getStatus() == LeaveStatus.PENDING)
                .forEach(this::displayRequest);
    }

    public void displayEmployeeHistory(int employeeId) {
        System.out.println("\n--- Employee Leave History ---");

        if (!employees.containsKey(employeeId)) {
            System.out.println("Employee not found: " + employeeId);
            return;
        }

        leaveRequests.stream()
                .filter(request -> request.getEmployeeId() == employeeId)
                .forEach(this::displayRequest);
    }

    public void sortRequestsById() {
        System.out.println("\n--- Leave Requests Sorted by ID ---");

        leaveRequests.stream()
                .sorted(Comparator.comparingInt(LeaveRequest::getRequestId))
                .forEach(this::displayRequest);
    }

    public void generateReport() {
        System.out.println("\n--- Leave Report ---");

        Map<LeaveStatus, Long> report = leaveRequests.stream()
                .collect(Collectors.groupingBy(
                        LeaveRequest::getStatus,
                        () -> new EnumMap<>(LeaveStatus.class),
                        Collectors.counting()));

        for (LeaveStatus status : LeaveStatus.values()) {
            System.out.println(status + ": " + report.getOrDefault(status, 0L));
        }

        System.out.println("Total Requests: " + leaveRequests.size());
    }

    private void displayRequest(LeaveRequest request) {
        Employees employee = employees.get(request.getEmployeeId());

        System.out.println(
                "Request ID: " + request.getRequestId()
                        + " | Employee: " + employee.getEmployeeName()
                        + " | Leave Days: " + request.getLeaveDays()
                        + " | Status: " + request.getStatus());
    }
}

public class EmployeeLeaveManagementSystem {
    public static void main(String[] args) {
        LeaveManagementService service = new LeaveManagementService();

        // Register employees
        service.registerEmployee(
                new Employees(101, "Rahul", "Development"));

        service.registerEmployee(
                new Employees(102, "Amit", "Testing"));

        service.registerEmployee(
                new Employees(103, "Priya", "HR"));

        // Submit leave requests
        service.applyForLeave(
                new LeaveRequest(1001, 101, 3));

        service.applyForLeave(
                new LeaveRequest(1002, 102, 2));

        service.applyForLeave(
                new LeaveRequest(1003, 103, 5));

        service.applyForLeave(
                new LeaveRequest(1004, 101, 1));

        // Test duplicate request
        System.out.println("\n--- Duplicate Request Test ---");

        service.applyForLeave(
                new LeaveRequest(1001, 102, 2));

        // Approve and reject requests
        System.out.println("\n--- HR Approval Process ---");

        service.approveLeave(1001);
        service.approveLeave(1002);
        service.rejectLeave(1003);

        // Display pending requests
        service.displayPendingRequests();

        // Display employee history
        service.displayEmployeeHistory(101);

        // Sort requests
        service.sortRequestsById();

        // Generate report
        service.generateReport();
    }
}
