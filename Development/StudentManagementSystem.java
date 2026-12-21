package Development;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class Student {
    private int studentId;
    private String studentName;
    private String course;
    private double marks;

    public Student(int studentId, String studentName, String course, double marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.course = course;
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getCourse() {
        return course;
    }

    public double marks() {
        return marks;
    }

    public void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
    }
}

class StudentManager {
    private Map<Integer, Student> students = new HashMap<>();
    private Set<Integer> studentIds = new HashSet<>();

    public void addStudent(Student student) {
        int id = student.getStudentId();

        if (!studentIds.add(id)) {
            System.out.println("Student ID already exists: " + id);
            return;
        }

        students.put(id, student);

        System.out.println("Student added successfully: " + id);
    }

    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student student : students.values()) {
            student.displayDetails();
            System.out.println("---------------------------");
        }
    }

    public void searchStudent(int studentId) {
        Student student = students.get(studentId);
        if (student != null) {
            System.out.println("Student found:");
            student.displayDetails();
        } else {

            System.out.println("Student not found: " + studentId);
        }
    }

    public void removeStudent(int studentId) {

        Student removedStudent = students.remove(studentId);

        if (removedStudent != null) {

            studentIds.remove(studentId);

            System.out.println("Student removed successfully: " + studentId);

        } else {

            System.out.println("Student not found: " + studentId);
        }
    }

    public void countStudents() {

        System.out.println("Total students: " + students.size());
    }
}

public class StudentManagementSystem {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();

        // Add students
        manager.addStudent(
                new Student(101, "Rahul", "Java", 85));

        manager.addStudent(
                new Student(102, "Amit", "Python", 78));

        manager.addStudent(
                new Student(103, "Priya", "Spring Boot", 92));

        System.out.println("\n--- Adding Duplicate Student ---");

        manager.addStudent(
                new Student(101, "Rahul Duplicate", "Java", 90));

        System.out.println("\n--- All Students ---");

        manager.displayStudents();

        System.out.println("\n--- Search Student ---");

        manager.searchStudent(102);

        System.out.println("\n--- Remove Student ---");

        manager.removeStudent(103);

        System.out.println("\n--- Student Count ---");

        manager.countStudents();
    }
}