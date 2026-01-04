package com.rag.ai_rag.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "student") // <-- confirm table name
public class StudentEntity {

    @Id
    @Column(name = "ssm_id")
    private Integer id;

    @Column(name = "ssm_student_id", nullable = false)
    private String studentId;

    @Column(name = "ssm_name", nullable = false)
    private String name;

    @Column(name = "ssm_email", nullable = false)
    private String email;

    @Column(name = "ssm_phone")
    private String phone;

    @Column(name = "ssm_date_of_birth", nullable = false)
    private LocalDate dateOfBirth;

    @Column(name = "ssm_gender", nullable = false)
    private String gender;

    @Column(name = "ssm_admission_date", nullable = false)
    private LocalDate admissionDate;

    @Column(name = "ssm_current_grade", nullable = false)
    private Integer currentGrade;

    @Column(name = "ssm_school_id", nullable = false)
    private Integer schoolId;

    @Column(name = "ssm_admission_no", nullable = false)
    private String admissionNo;

    @Column(name = "ssm_father_name")
    private String fatherName;

    @Column(name = "ssm_mother_name")
    private String motherName;

    @Column(name = "ssm_guardian_name")
    private String guardianName;

    @Column(name = "ssm_guardian_relation")
    private String guardianRelation;

}

