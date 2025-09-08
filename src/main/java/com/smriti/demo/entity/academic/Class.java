package com.smriti.demo.entity.academic;

import com.smriti.demo.entity.user.Student;
import com.smriti.demo.entity.user.Teacher;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "classes")
public class Class {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "class_name", nullable = false, length = 50)
    private String className;

    @Column(name = "class_code", unique = true, nullable = false, length = 20)
    private String classCode;

    @Column(name = "grade_level", nullable = false)
    private Integer gradeLevel;

    @Column(name = "section", length = 10)
    private String section;

    @Column(name = "academic_year", nullable = false, length = 10)
    private String academicYear;

    @Column(name = "max_students")
    private Integer maxStudents = 30;

    @Column(name = "room_number", length = 20)
    private String roomNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "class_teacher_id")
    private Teacher classTeacher;

    @OneToMany(mappedBy = "currentClass", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Student> students = new ArrayList<>();

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private ClassStatus status = ClassStatus.ACTIVE;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "created_by")
    private Long createdBy;

    // Constructors
    public Class() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public Class(String className, String classCode, Integer gradeLevel, String academicYear) {
        this();
        this.className = className;
        this.classCode = classCode;
        this.gradeLevel = gradeLevel;
        this.academicYear = academicYear;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // Helper methods
    public String getFullClassName() {
        return className + (section != null ? " - " + section : "");
    }

    public String getDisplayName() {
        StringBuilder displayName = new StringBuilder();
        displayName.append("Grade ").append(gradeLevel);
        if (section != null && !section.trim().isEmpty()) {
            displayName.append(" - Section ").append(section);
        }
        displayName.append(" (").append(className).append(")");
        return displayName.toString();
    }

    public boolean isActive() {
        return status == ClassStatus.ACTIVE;
    }

    public int getCurrentStudentCount() {
        return students != null ? students.size() : 0;
    }

    public boolean canAcceptMoreStudents() {
        return getCurrentStudentCount() < maxStudents;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public String getClassCode() { return classCode; }
    public void setClassCode(String classCode) { this.classCode = classCode; }

    public Integer getGradeLevel() { return gradeLevel; }
    public void setGradeLevel(Integer gradeLevel) { this.gradeLevel = gradeLevel; }

    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }

    public String getAcademicYear() { return academicYear; }
    public void setAcademicYear(String academicYear) { this.academicYear = academicYear; }

    public Integer getMaxStudents() { return maxStudents; }
    public void setMaxStudents(Integer maxStudents) { this.maxStudents = maxStudents; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public Teacher getClassTeacher() { return classTeacher; }
    public void setClassTeacher(Teacher classTeacher) { this.classTeacher = classTeacher; }

    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public ClassStatus getStatus() { return status; }
    public void setStatus(ClassStatus status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public Long getCreatedBy() { return createdBy; }
    public void setCreatedBy(Long createdBy) { this.createdBy = createdBy; }
}