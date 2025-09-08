package com.smriti.demo.service;

import com.smriti.demo.entity.assessment.Grade;
import com.smriti.demo.entity.assessment.Exam;
import com.smriti.demo.entity.user.Student;
import com.smriti.demo.repository.GradeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Map;
import java.util.HashMap;

@Service
@Transactional
public class GradeService {

    @Autowired
    private GradeRepository gradeRepository;

    public List<Grade> getAllGrades() {
        return gradeRepository.findAll();
    }

    public Optional<Grade> getGradeById(Long id) {
        return gradeRepository.findById(id);
    }

    public List<Grade> getGradesByStudent(Student student) {
        return gradeRepository.findByStudent(student);
    }

    public List<Grade> getGradesByExam(Exam exam) {
        return gradeRepository.findByExam(exam);
    }

    public List<Grade> getGradesByStudentAndSubject(Long studentId, Long subjectId) {
        return gradeRepository.findByStudentAndSubject(studentId, subjectId);
    }

    public Grade createOrUpdateGrade(Grade grade) {
        // Calculate letter grade based on percentage
        if (grade.getMarksObtained() != null && grade.getExam().getMaxMarks() != null) {
            // Convert both to BigDecimal for division, then to double
            java.math.BigDecimal marksObtained = new java.math.BigDecimal(grade.getMarksObtained().toString());
            java.math.BigDecimal maxMarks = new java.math.BigDecimal(grade.getExam().getMaxMarks().toString());
            double percentage = marksObtained.divide(maxMarks, 4, java.math.RoundingMode.HALF_UP).doubleValue() * 100;
            grade.setLetterGrade(calculateLetterGrade(percentage));
            grade.setGradePoints(calculateGradePoints(percentage));
        }
        
        return gradeRepository.save(grade);
    }

    public void deleteGrade(Long id) {
        gradeRepository.deleteById(id);
    }

    public Double getAverageGrade(Long studentId, Long subjectId) {
        return gradeRepository.getAverageMarksByStudentAndSubject(studentId, subjectId);
    }

    public Map<String, Object> getStudentGradeReport(Long studentId) {
        List<Grade> grades = gradeRepository.findByStudent(
            new Student() {{ setId(studentId); }}
        );
        
        double totalMarks = 0;
        double totalMaxMarks = 0;
        int gradeCount = 0;
        
        for (Grade grade : grades) {
            if (grade.getMarksObtained() != null && grade.getExam().getMaxMarks() != null) {
                totalMarks += grade.getMarksObtained();
                totalMaxMarks += grade.getExam().getMaxMarks().doubleValue();
                gradeCount++;
            }
        }
        
        double overallPercentage = totalMaxMarks > 0 ? (totalMarks / totalMaxMarks) * 100 : 0;
        String overallGrade = calculateLetterGrade(overallPercentage);
        
        Map<String, Object> report = new HashMap<>();
        report.put("grades", grades);
        report.put("totalGrades", gradeCount);
        report.put("overallPercentage", overallPercentage);
        report.put("overallGrade", overallGrade);
        report.put("totalMarksObtained", totalMarks);
        report.put("totalMaxMarks", totalMaxMarks);
        
        return report;
    }

    private String calculateLetterGrade(double percentage) {
        if (percentage >= 90) return "A+";
        else if (percentage >= 80) return "A";
        else if (percentage >= 70) return "B+";
        else if (percentage >= 60) return "B";
        else if (percentage >= 50) return "C+";
        else if (percentage >= 40) return "C";
        else return "F";
    }

    private Double calculateGradePoints(double percentage) {
        if (percentage >= 90) return 4.0;
        else if (percentage >= 80) return 3.7;
        else if (percentage >= 70) return 3.3;
        else if (percentage >= 60) return 3.0;
        else if (percentage >= 50) return 2.7;
        else if (percentage >= 40) return 2.0;
        else return 0.0;
    }

    public List<Grade> getClassSubjectGrades(Long classId, Long subjectId) {
        return gradeRepository.findByClassAndSubject(classId, subjectId);
    }
}