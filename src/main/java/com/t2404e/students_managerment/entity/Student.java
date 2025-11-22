package com.t2404e.students_managerment.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Table(name = "students")
@Data
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must be less than 100 characters")
    private String name;

    @NotBlank(message = "Code is required")
    @Column(unique = true)
    private String code;

    private String status = "ACTIVE";  // Default ACTIVE, có thể là Enum nếu muốn

    @Email(message = "Invalid email format")
    private String email;

    @ManyToOne
    @JoinColumn(name = "class_id")
    private ClassRoom clazz;
}