package com.smriti.demo.repository;

import com.smriti.demo.entity.assessment.Attendance;
import com.smriti.demo.entity.assessment.AttendanceStatus;
import com.smriti.demo.entity.user.Student;
import com.smriti.demo.entity.academic.Class;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    
    Optional<Attendance> findByStudentAndDate(Student student, LocalDate date);
    
    List<Attendance> findByStudentClassAndDate(Class studentClass, LocalDate date);
    
    List<Attendance> findByStudentAndDateBetween(Student student, LocalDate startDate, LocalDate endDate);
    
    @Query("SELECT a FROM Attendance a WHERE a.student.id = :studentId AND a.date BETWEEN :startDate AND :endDate")
    List<Attendance> findAttendanceByStudentAndDateRange(@Param("studentId") Long studentId, 
                                                         @Param("startDate") LocalDate startDate, 
                                                         @Param("endDate") LocalDate endDate);
    
    @Query("SELECT COUNT(a) FROM Attendance a WHERE a.student.id = :studentId AND a.status = :status AND a.date BETWEEN :startDate AND :endDate")
    Long countByStudentAndStatusAndDateRange(@Param("studentId") Long studentId, 
                                           @Param("status") AttendanceStatus status,
                                           @Param("startDate") LocalDate startDate, 
                                           @Param("endDate") LocalDate endDate);
    
    @Query("SELECT a FROM Attendance a WHERE a.studentClass.id = :classId AND a.date = :date")
    List<Attendance> findByClassAndDate(@Param("classId") Long classId, @Param("date") LocalDate date);
}
