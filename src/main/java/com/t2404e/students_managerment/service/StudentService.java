package com.t2404e.students_managerment.service;
import com.t2404e.students_managerment.entity.Student;
import com.t2404e.students_managerment.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> filterStudents(String name, String code) {
        if (name != null && !name.isEmpty()) {
            return studentRepository.findByNameContainingIgnoreCase(name);
        } else if (code != null && !code.isEmpty()) {
            return studentRepository.findByCodeContaining(code);
        }
        return getAllStudents();
    }

    public void updateStatus(List<Long> ids, String newStatus) {
        List<Student> students = studentRepository.findAllById(ids);
        for (Student s : students) {
            s.setStatus(newStatus);
        }
        studentRepository.saveAll(students);
    }
}
