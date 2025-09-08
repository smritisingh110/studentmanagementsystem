package com.smriti.demo.entity.user;

import com.smriti.demo.entity.academic.Subject;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@DiscriminatorValue("TEACHER")
public class Teacher extends User {

    @Column(name = "employee_id", unique = true, nullable = false, length = 20)
    private String employeeId;

    @Column(length = 50)
    private String department;

    @Column(columnDefinition = "TEXT")
    private String qualification;

    @Column(name = "experience_years")
    private Integer experienceYears = 0;

    @Column(name = "join_date", nullable = false)
    private LocalDate joinDate;

    @Column(precision = 10, scale = 2)
    private BigDecimal salary;

    @Column(length = 100)
    private String specialization;

    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
        name = "teacher_subjects",
        joinColumns = @JoinColumn(name = "teacher_id"),
        inverseJoinColumns = @JoinColumn(name = "subject_id")
    )
    private List<Subject> subjects = new ArrayList<>();

    // Constructors
    public Teacher() {
        super();
        this.setRole(UserRole.TEACHER);
    }

    public Teacher(String username, String email, String firstName, String lastName,
                   String employeeId, LocalDate joinDate) {
        super(username, email, firstName, lastName, UserRole.TEACHER);
        this.employeeId = employeeId;
        this.joinDate = joinDate;
    }

    // Getters and Setters
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }

    public Integer getExperienceYears() { return experienceYears; }
    public void setExperienceYears(Integer experienceYears) { this.experienceYears = experienceYears; }

    public LocalDate getJoinDate() { return joinDate; }
    public void setJoinDate(LocalDate joinDate) { this.joinDate = joinDate; }

    public BigDecimal getSalary() { return salary; }
    public void setSalary(BigDecimal salary) { this.salary = salary; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public List<Subject> getSubjects() { return subjects; }
    public void setSubjects(List<Subject> subjects) { this.subjects = subjects; }

    // Helper methods for subject management
    public void addSubject(Subject subject) {
        if (this.subjects == null) {
            this.subjects = new ArrayList<>();
        }
        if (!this.subjects.contains(subject)) {
            this.subjects.add(subject);
            if (subject.getTeachers() == null) {
                subject.setTeachers(new ArrayList<>());
            }
            if (!subject.getTeachers().contains(this)) {
                subject.getTeachers().add(this);
            }
        }
    }

    public void removeSubject(Subject subject) {
        if (this.subjects != null) {
            this.subjects.remove(subject);
            if (subject.getTeachers() != null) {
                subject.getTeachers().remove(this);
            }
        }
    }

    public int getSubjectCount() {
        return this.subjects != null ? this.subjects.size() : 0;
    }

    public boolean hasSubject(Subject subject) {
        return this.subjects != null && this.subjects.contains(subject);
    }
}