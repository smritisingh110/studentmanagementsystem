package com.smriti.demo.repository;

import com.smriti.demo.entity.user.Student;
import com.smriti.demo.entity.academic.Class;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    
    Optional<Student> findByStudentId(String studentId);
    
    Optional<Student> findByAdmissionNumber(String admissionNumber);
    
    List<Student> findByCurrentClass(Class currentClass);
    
    @Query("SELECT s FROM Student s WHERE s.currentClass.id = :classId")
    List<Student> findByClassId(@Param("classId") Long classId);
    
    @Query("SELECT s FROM Student s WHERE s.parent.id = :parentId")
    List<Student> findByParentId(@Param("parentId") Long parentId);
    
    @Query("SELECT COUNT(s) FROM Student s WHERE s.currentClass.id = :classId")
    Long countStudentsByClassId(@Param("classId") Long classId);
    
    boolean existsByStudentId(String studentId);
    
    boolean existsByAdmissionNumber(String admissionNumber);
}