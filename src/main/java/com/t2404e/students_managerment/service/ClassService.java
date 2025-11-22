package com.t2404e.students_managerment.service;
import com.t2404e.students_managerment.entity.ClassRoom;
import com.t2404e.students_managerment.repository.ClassRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassService {
    @Autowired
    private ClassRepository classRepository;

    public List<ClassRoom> getAllClasses() {
        return classRepository.findAll();
    }

    // Thêm method khác nếu cần
}
