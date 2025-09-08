package com.smriti.demo.entity.user;

import com.smriti.demo.entity.academic.Class;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@DiscriminatorValue("STUDENT")
@PrimaryKeyJoinColumn(name = "user_id")
public class Student extends User {

    @Column(name = "student_id", unique = true, nullable = false, length = 20)
    private String studentId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "class_id")
    private Class currentClass; // Changed from 'studentClass' to 'currentClass'

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Parent parent;

    @Column(name = "admission_date", nullable = false)
    private LocalDate admissionDate;

    @Column(name = "admission_number", unique = true, length = 20)
    private String admissionNumber;

    @Column(name = "roll_number", length = 10)
    private String rollNumber;

    @Column(name = "blood_group", length = 5)
    private String bloodGroup;

    @Column(name = "medical_conditions", columnDefinition = "TEXT")
    private String medicalConditions;

    @Column(name = "previous_school", length = 100)
    private String previousSchool;

    @Column(name = "transport_required")
    private Boolean transportRequired = false;

    // Constructors
    public Student() {
        super();
        this.setRole(UserRole.STUDENT);
    }

    public Student(String username, String email, String firstName, String lastName, 
                   String studentId, LocalDate admissionDate) {
        super(username, email, firstName, lastName, UserRole.STUDENT);
        this.studentId = studentId;
        this.admissionDate = admissionDate;
    }

    // Getters and Setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public Class getCurrentClass() { return currentClass; } // Changed getter name
    public void setCurrentClass(Class currentClass) { this.currentClass = currentClass; } // Changed setter name

    public Parent getParent() { return parent; }
    public void setParent(Parent parent) { this.parent = parent; }

    public LocalDate getAdmissionDate() { return admissionDate; }
    public void setAdmissionDate(LocalDate admissionDate) { this.admissionDate = admissionDate; }

    public String getAdmissionNumber() { return admissionNumber; }
    public void setAdmissionNumber(String admissionNumber) { this.admissionNumber = admissionNumber; }

    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }

    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }

    public String getMedicalConditions() { return medicalConditions; }
    public void setMedicalConditions(String medicalConditions) { this.medicalConditions = medicalConditions; }

    public String getPreviousSchool() { return previousSchool; }
    public void setPreviousSchool(String previousSchool) { this.previousSchool = previousSchool; }

    public Boolean getTransportRequired() { return transportRequired; }
    public void setTransportRequired(Boolean transportRequired) { this.transportRequired = transportRequired; }
}