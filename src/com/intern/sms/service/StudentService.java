
package com.intern.sms.service;

import com.intern.sms.exception.StudentNotFoundException;
import com.intern.sms.model.Student;
import com.intern.sms.repository.StudentRepository;

import java.util.List;
import java.util.Locale;

public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student addStudent(String name, String email,
                              String course, int year, double cgpa) {
        name = name == null ? "" : name.trim();
        email = email == null ? "" : email.trim();
        course = course == null ? "" : course.trim();

        validate(name, email, course, year, cgpa);
        checkDuplicateEmail(email, -1);

        Student student = new Student(0, name, email, course, year, cgpa);
        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student updateStudent(int id, String name, String email,
                                 String course, int year, double cgpa) {
        Student existingStudent = getStudentById(id);

        name = name == null ? "" : name.trim();
        email = email == null ? "" : email.trim();
        course = course == null ? "" : course.trim();

        validate(name, email, course, year, cgpa);
        checkDuplicateEmail(email, id);

        Student updatedStudent = new Student(
                existingStudent.getId(),
                name, email, course, year, cgpa
        );

        if (!repository.update(updatedStudent)) {
            throw new StudentNotFoundException(id);
        }

        return updatedStudent;
    }

    public void deleteStudent(int id) {
        getStudentById(id);

        if (!repository.deleteById(id)) {
            throw new StudentNotFoundException(id);
        }
    }

    private void validate(String name, String email,
                          String course, int year, double cgpa) {
        if (!name.matches("[a-zA-Z ]{2,50}")) {
            throw new IllegalArgumentException(
                    "Name must contain 2-50 letters and spaces only."
            );
        }

        if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException(
                    "Please enter a valid email address."
            );
        }

        if (course.isEmpty()) {
            throw new IllegalArgumentException("Course is required.");
        }

        if (year < 1 || year > 4) {
            throw new IllegalArgumentException(
                    "Year must be between 1 and 4."
            );
        }

        if (!Double.isFinite(cgpa) || cgpa < 0 || cgpa > 10) {
            throw new IllegalArgumentException(
                    "CGPA must be between 0.0 and 10.0."
            );
        }
    }

    private void checkDuplicateEmail(String email, int excludedId) {
        String normalizedEmail = email.toLowerCase(Locale.ROOT);

        boolean duplicate = repository.findAll().stream()
                .anyMatch(student ->
                        student.getId() != excludedId
                                && student.getEmail()
                                .equalsIgnoreCase(normalizedEmail)
                );

        if (duplicate) {
            throw new IllegalArgumentException(
                    "This email is already registered."
            );
        }
    }
}

