package com.smriti.demo.service;

import com.smriti.demo.entity.assessment.Attendance;
import com.smriti.demo.entity.assessment.AttendanceStatus;
import com.smriti.demo.entity.user.Student;
import com.smriti.demo.entity.academic.Class;
import com.smriti.demo.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Optional;

@Service
@Transactional
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    public List<Attendance> getAttendanceByClass(Class studentClass, LocalDate date) {
        return attendanceRepository.findByStudentClassAndDate(studentClass, date);
    }

    public List<Attendance> getAttendanceByStudent(Student student, LocalDate startDate, LocalDate endDate) {
        return attendanceRepository.findByStudentAndDateBetween(student, startDate, endDate);
    }

    public Attendance markAttendance(Student student, Class studentClass, LocalDate date, AttendanceStatus status) {
        Optional<Attendance> existingAttendance = attendanceRepository.findByStudentAndDate(student, date);
        
        if (existingAttendance.isPresent()) {
            Attendance attendance = existingAttendance.get();
            attendance.setStatus(status);
            return attendanceRepository.save(attendance);
        } else {
            Attendance attendance = new Attendance(student, studentClass, date, status);
            return attendanceRepository.save(attendance);
        }
    }

    public void markClassAttendance(List<Student> students, Class studentClass, LocalDate date, 
                                   Map<Long, AttendanceStatus> attendanceMap) {
        for (Student student : students) {
            AttendanceStatus status = attendanceMap.getOrDefault(student.getId(), AttendanceStatus.ABSENT);
            markAttendance(student, studentClass, date, status);
        }
    }

    public Map<String, Object> getAttendanceStatistics(Long studentId, YearMonth month) {
        LocalDate startDate = month.atDay(1);
        LocalDate endDate = month.atEndOfMonth();
        
        Long totalDays = (long) month.lengthOfMonth();
        Long presentDays = attendanceRepository.countByStudentAndStatusAndDateRange(
            studentId, AttendanceStatus.PRESENT, startDate, endDate);
        Long absentDays = attendanceRepository.countByStudentAndStatusAndDateRange(
            studentId, AttendanceStatus.ABSENT, startDate, endDate);
        Long lateDays = attendanceRepository.countByStudentAndStatusAndDateRange(
            studentId, AttendanceStatus.LATE, startDate, endDate);
        
        Double attendancePercentage = totalDays > 0 ? (presentDays.doubleValue() / totalDays) * 100 : 0.0;
        
        Map<String, Object> statistics = new HashMap<>();
        statistics.put("totalDays", totalDays);
        statistics.put("presentDays", presentDays);
        statistics.put("absentDays", absentDays);
        statistics.put("lateDays", lateDays);
        statistics.put("attendancePercentage", attendancePercentage);
        
        return statistics;
    }

    public List<Attendance> getClassAttendanceForDate(Long classId, LocalDate date) {
        return attendanceRepository.findByClassAndDate(classId, date);
    }

    public Map<String, Object> getClassAttendanceStatistics(Long classId, LocalDate date) {
        List<Attendance> attendanceList = attendanceRepository.findByClassAndDate(classId, date);
        
        long totalStudents = attendanceList.size();
        long presentCount = attendanceList.stream()
            .mapToLong(a -> a.getStatus() == AttendanceStatus.PRESENT ? 1 : 0)
            .sum();
        long absentCount = attendanceList.stream()
            .mapToLong(a -> a.getStatus() == AttendanceStatus.ABSENT ? 1 : 0)
            .sum();
        long lateCount = attendanceList.stream()
            .mapToLong(a -> a.getStatus() == AttendanceStatus.LATE ? 1 : 0)
            .sum();
        
        Double attendancePercentage = totalStudents > 0 ? (presentCount * 100.0) / totalStudents : 0.0;
        
        Map<String, Object> statistics = new HashMap<>();
        statistics.put("totalStudents", totalStudents);
        statistics.put("presentCount", presentCount);
        statistics.put("absentCount", absentCount);
        statistics.put("lateCount", lateCount);
        statistics.put("attendancePercentage", attendancePercentage);
        
        return statistics;
    }
}