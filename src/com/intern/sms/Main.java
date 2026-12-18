
package com.intern.sms;

import com.intern.sms.exception.StudentNotFoundException;
import com.intern.sms.model.Student;
import com.intern.sms.repository.MySQLStudentRepository;
import com.intern.sms.repository.StudentRepository;
import com.intern.sms.service.StudentService;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static StudentService service;

    public static void main(String[] args) {
        StudentRepository repository = new MySQLStudentRepository();
        service = new StudentService(repository);

        boolean running = true;

        while (running) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = readInt();

            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> viewAllStudents();
                    case 3 -> searchStudent();
                    case 4 -> updateStudent();
                    case 5 -> deleteStudent();
                    case 6 -> {
                        running = false;
                        System.out.println("Application closed.");
                    }
                    default -> System.out.println(
                            "Invalid choice. Please enter 1-6."
                    );
                }
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
    }

    private static void addStudent() {
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Course: ");
        String course = sc.nextLine();

        System.out.print("Year (1-4): ");
        int year = readInt();

        System.out.print("CGPA (0-10): ");
        double cgpa = readDouble();

        Student student = service.addStudent(
                name, email, course, year, cgpa
        );

        System.out.println(
                "Student added successfully with ID " + student.getId()
        );
    }

    private static void viewAllStudents() {
        List<Student> students = service.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.printf(
                "%-5s %-22s %-30s %-10s %-6s %-6s%n",
                "ID", "Name", "Email", "Course", "Year", "CGPA"
        );

        System.out.println("-".repeat(85));

        for (Student student : students) {
            System.out.printf(
                    "%-5d %-22s %-30s %-10s %-6d %-6.2f%n",
                    student.getId(),
                    student.getName(),
                    student.getEmail(),
                    student.getCourse(),
                    student.getYear(),
                    student.getCgpa()
            );
        }
    }

    private static void searchStudent() {
        System.out.print("Enter ID: ");
        int id = readInt();

        Student student = service.getStudentById(id);
        System.out.println(student);
    }

    private static void updateStudent() {
        System.out.print("Enter ID to update: ");
        int id = readInt();

        System.out.print("New name: ");
        String name = sc.nextLine();

        System.out.print("New email: ");
        String email = sc.nextLine();

        System.out.print("New course: ");
        String course = sc.nextLine();

        System.out.print("New year (1-4): ");
        int year = readInt();

        System.out.print("New CGPA (0-10): ");
        double cgpa = readDouble();

        service.updateStudent(id, name, email, course, year, cgpa);
        System.out.println("Student updated successfully.");
    }

    private static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        int id = readInt();

        service.deleteStudent(id);
        System.out.println("Student deleted successfully.");
    }

    private static int readInt() {
        while (true) {
            String input = sc.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid whole number: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            String input = sc.nextLine().trim();

            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
