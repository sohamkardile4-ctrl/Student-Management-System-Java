
package com.intern.sms.repository;

import com.intern.sms.dao.StudentDAO;
import com.intern.sms.model.Student;

import java.util.List;
import java.util.Optional;

public class MySQLStudentRepository implements com.intern.sms.repository.StudentRepository {

    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    public Student save(Student student) {
        Student savedStudent = studentDAO.addStudent(student);

        if (savedStudent == null) {
            throw new RuntimeException("Failed to save student");
        }

        return savedStudent;
    }

    @Override
    public List<Student> findAll() {
        return studentDAO.getAllStudents();
    }

    @Override
    public Optional<Student> findById(int id) {
        return Optional.ofNullable(
                studentDAO.findStudentById(id)
        );
    }

    @Override
    public boolean update(Student student) {
        return studentDAO.updateStudent(student);
    }

    @Override
    public boolean deleteById(int id) {
        return studentDAO.deleteStudent(id);
    }
}
