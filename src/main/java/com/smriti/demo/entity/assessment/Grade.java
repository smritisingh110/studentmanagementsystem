package com.smriti.demo.entity.assessment;

import com.smriti.demo.entity.user.Student;
import com.smriti.demo.entity.user.Teacher;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "grades")
public class Grade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exam_id", nullable = false)
    private Exam exam;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @Column(name = "marks_obtained")
    private Double marksObtained;

    @Column(name = "letter_grade")
    private String letterGrade;

    @Column(name = "grade_points")
    private Double gradePoints;

    private String remarks;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "graded_by")
    private Teacher gradedBy;

    @Column(name = "graded_at")
    private LocalDateTime gradedAt;

    @Column(name = "is_absent")
    private Boolean isAbsent = false;

    // Constructors
    public Grade() {}

    public Grade(Exam exam, Student student, Double marksObtained) {
        this.exam = exam;
        this.student = student;
        this.marksObtained = marksObtained;
        this.gradedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Exam getExam() { return exam; }
    public void setExam(Exam exam) { this.exam = exam; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public Double getMarksObtained() { return marksObtained; }
    public void setMarksObtained(Double marksObtained) { this.marksObtained = marksObtained; }

    public String getLetterGrade() { return letterGrade; }
    public void setLetterGrade(String letterGrade) { this.letterGrade = letterGrade; }

    public Double getGradePoints() { return gradePoints; }
    public void setGradePoints(Double gradePoints) { this.gradePoints = gradePoints; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public Teacher getGradedBy() { return gradedBy; }
    public void setGradedBy(Teacher gradedBy) { this.gradedBy = gradedBy; }

    public LocalDateTime getGradedAt() { return gradedAt; }
    public void setGradedAt(LocalDateTime gradedAt) { this.gradedAt = gradedAt; }

    public Boolean getIsAbsent() { return isAbsent; }
    public void setIsAbsent(Boolean isAbsent) { this.isAbsent = isAbsent; }

    // Helper method to calculate percentage
    public Double getPercentage() {
        if (marksObtained != null && exam != null && exam.getMaxMarks() != null) {
            return (marksObtained / exam.getMaxMarks().doubleValue()) * 100;
        }
        return null;
    }
}
