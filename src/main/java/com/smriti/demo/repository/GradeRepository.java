package com.smriti.demo.repository;

import com.smriti.demo.entity.assessment.Grade;
import com.smriti.demo.entity.assessment.Exam;
import com.smriti.demo.entity.user.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {
    
    Optional<Grade> findByExamAndStudent(Exam exam, Student student);
    
    List<Grade> findByStudent(Student student);
    
    List<Grade> findByExam(Exam exam);
    
    @Query("SELECT g FROM Grade g WHERE g.student.id = :studentId AND g.exam.subject.id = :subjectId")
    List<Grade> findByStudentAndSubject(@Param("studentId") Long studentId, @Param("subjectId") Long subjectId);
    
    @Query("SELECT AVG(g.marksObtained) FROM Grade g WHERE g.student.id = :studentId AND g.exam.subject.id = :subjectId")
    Double getAverageMarksByStudentAndSubject(@Param("studentId") Long studentId, @Param("subjectId") Long subjectId);
    
    @Query("SELECT g FROM Grade g WHERE g.exam.examClass.id = :classId AND g.exam.subject.id = :subjectId")
    List<Grade> findByClassAndSubject(@Param("classId") Long classId, @Param("subjectId") Long subjectId);
}
