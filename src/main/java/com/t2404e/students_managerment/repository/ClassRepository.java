package com.t2404e.students_managerment.repository;

import com.t2404e.students_managerment.entity.ClassRoom;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassRepository extends JpaRepository<ClassRoom, Long> {
}
