
package com.intern.sms.repository;
import com.intern.sms.repository.StudentRepository;
import com.intern.sms.model.Student;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryStudentRepository implements StudentRepository {

    private final Map<Integer, Student> students = new HashMap<>();
    private int nextId = 1;

    @Override
    public Student save(Student student) {
        Student savedStudent = new Student(
                nextId++,
                student.getName(),
                student.getEmail(),
                student.getCourse(),
                student.getYear(),
                student.getCgpa()
        );

        students.put(savedStudent.getId(), savedStudent);
        return savedStudent;
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }

    @Override
    public Optional<Student> findById(int id) {
        return Optional.ofNullable(students.get(id));
    }

    @Override
    public boolean update(Student student) {
        if (!students.containsKey(student.getId())) {
            return false;
        }

        students.put(student.getId(), student);
        return true;
    }

    @Override
    public boolean deleteById(int id) {
        return students.remove(id) != null;
    }
}
