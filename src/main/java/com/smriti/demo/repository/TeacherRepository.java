package com.smriti.demo.repository;

import com.smriti.demo.entity.user.Teacher;
import com.smriti.demo.entity.academic.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {
    
    Optional<Teacher> findByEmployeeId(String employeeId);
    
    List<Teacher> findByDepartment(String department);
    
    @Query("SELECT t FROM Teacher t JOIN t.subjects s WHERE s.id = :subjectId")
    List<Teacher> findBySubjectId(@Param("subjectId") Long subjectId);
    
    @Query("SELECT t FROM Teacher t JOIN t.subjects s WHERE s = :subject")
    List<Teacher> findBySubject(@Param("subject") Subject subject);
    
    boolean existsByEmployeeId(String employeeId);
}
