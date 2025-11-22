package com.t2404e.students_managerment.controller;
import com.t2404e.students_managerment.entity.Student;
import com.t2404e.students_managerment.repository.StudentRepository;
import com.t2404e.students_managerment.service.ClassService;
import com.t2404e.students_managerment.service.StudentService;
import jakarta.validation.Valid;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {
    private final StudentRepository studentRepository;
    @Autowired
    private StudentService studentService;

    @Autowired
    private ClassService classService;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/new")
    public String showNewForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("classes", classService.getAllClasses());
        return "student-form";
    }

    @PostMapping("/save")
    public String saveStudent(@Valid @ModelAttribute("student") Student student, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("classes", classService.getAllClasses());
            return "student-form";
        }
        studentService.saveStudent(student);
        return "redirect:/students";
    }

    @GetMapping
    public String listStudents(@RequestParam(required = false) String name,
                               @RequestParam(required = false) String code,
                               Model model) {
        List<Student> students = studentService.filterStudents(name, code);
        model.addAttribute("students", students);
        return "student-list";
    }

    @PostMapping("/updateStatus")
    public String updateStatus(@RequestParam("selectedIds") List<Long> ids,
                               @RequestParam("newStatus") String newStatus) {
        studentService.updateStatus(ids, newStatus);
        return "redirect:/students";
    }

    @PostMapping("/import")
    public String importStudents(@RequestParam("file") MultipartFile file, Model model) {
        if (file.isEmpty()) {
            model.addAttribute("message", "Please select a file");
            return "student-list";
        }
        try (XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream())) {
            XSSFSheet sheet = workbook.getSheetAt(0);
            List<Student> students = new ArrayList<>();
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {  // Skip header
                Row row = sheet.getRow(i);
                Student s = new Student();
                s.setName(row.getCell(0).getStringCellValue());
                s.setCode(row.getCell(1).getStringCellValue());
                s.setEmail(row.getCell(2).getStringCellValue());
                // Tìm class bằng ID hoặc name, ví dụ: Long classId = (long) row.getCell(3).getNumericCellValue(); s.setClazz(classRepository.findById(classId).orElse(null));
                // Validate: Kiểm tra code unique bằng query, email bằng regex...
                if (studentRepository.existsByCode(s.getCode())) {
                    // Handle error: Có thể add vào list errors
                    continue;  // Skip hoặc rollback
                }
                students.add(s);
            }
            studentRepository.saveAll(students);  // Batch insert
            model.addAttribute("message", "Imported successfully");
        } catch (Exception e) {
            model.addAttribute("message", "Error: " + e.getMessage());
        }
        return "redirect:/students";
    }
}
