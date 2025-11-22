package com.t2404e.students_managerment.repository;
import com.t2404e.students_managerment.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByNameContainingIgnoreCase(String name);
    List<Student> findByCodeContaining(String code);
    boolean existsByCode(String Code);
}