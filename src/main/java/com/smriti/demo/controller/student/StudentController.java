package com.smriti.demo.controller.student;

import com.smriti.demo.entity.user.Student;
import com.smriti.demo.entity.user.User;
import com.smriti.demo.entity.assessment.Grade;
import com.smriti.demo.entity.assessment.Attendance;
import com.smriti.demo.service.StudentService;
import com.smriti.demo.service.UserService;
import com.smriti.demo.service.GradeService;
import com.smriti.demo.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Controller
@RequestMapping("/student")
@PreAuthorize("hasAnyAuthority('STUDENT', 'TEACHER', 'ADMIN')")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private UserService userService;

    @Autowired
    private GradeService gradeService;

    @Autowired
    private AttendanceService attendanceService;

    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication authentication) {
        User user = userService.getUserByUsername(authentication.getName()).orElse(null);
        Student student = null;
        
        if (user != null) {
            // Try to find student by user
            student = studentService.getAllStudents().stream()
                .filter(s -> s.getUsername().equals(user.getUsername()))
                .findFirst()
                .orElse(null);
        }
        
        model.addAttribute("student", student);
        
        if (student != null) {
            try {
                List<Grade> grades = gradeService.getGradesByStudent(student);
                Map<String, Object> attendanceStats = attendanceService.getAttendanceStatistics(
                    student.getId(), YearMonth.now());
                
                model.addAttribute("grades", grades);
                model.addAttribute("attendanceStats", attendanceStats);
            } catch (Exception e) {
                model.addAttribute("grades", List.of());
                model.addAttribute("attendanceStats", new HashMap<>());
            }
        }
        
        return "student/dashboard";
    }

    @GetMapping("/profile")
    public String profile(Model model, Authentication authentication) {
        User user = userService.getUserByUsername(authentication.getName()).orElse(null);
        Student student = null;
        
        if (user != null) {
            student = studentService.getAllStudents().stream()
                .filter(s -> s.getUsername().equals(user.getUsername()))
                .findFirst()
                .orElse(null);
        }
        
        model.addAttribute("student", student);
        return "student/profile";
    }

    @GetMapping("/grades")
    public String grades(Model model, Authentication authentication) {
        User user = userService.getUserByUsername(authentication.getName()).orElse(null);
        Student student = null;
        
        if (user != null) {
            student = studentService.getAllStudents().stream()
                .filter(s -> s.getUsername().equals(user.getUsername()))
                .findFirst()
                .orElse(null);
        }
        
        if (student != null) {
            try {
                Map<String, Object> gradeReport = gradeService.getStudentGradeReport(student.getId());
                model.addAttribute("gradeReport", gradeReport);
            } catch (Exception e) {
                model.addAttribute("gradeReport", new HashMap<>());
            }
        }
        
        return "student/grades";
    }

    @GetMapping("/attendance")
    public String attendance(Model model, Authentication authentication,
                           @RequestParam(required = false) String month) {
        User user = userService.getUserByUsername(authentication.getName()).orElse(null);
        Student student = null;
        
        if (user != null) {
            student = studentService.getAllStudents().stream()
                .filter(s -> s.getUsername().equals(user.getUsername()))
                .findFirst()
                .orElse(null);
        }
        
        if (student != null) {
            YearMonth selectedMonth = month != null ? YearMonth.parse(month) : YearMonth.now();
            LocalDate startDate = selectedMonth.atDay(1);
            LocalDate endDate = selectedMonth.atEndOfMonth();
            
            try {
                List<Attendance> attendanceList = attendanceService.getAttendanceByStudent(student, startDate, endDate);
                Map<String, Object> attendanceStats = attendanceService.getAttendanceStatistics(student.getId(), selectedMonth);
                
                model.addAttribute("attendanceList", attendanceList);
                model.addAttribute("attendanceStats", attendanceStats);
                model.addAttribute("selectedMonth", selectedMonth);
            } catch (Exception e) {
                model.addAttribute("attendanceList", List.of());
                model.addAttribute("attendanceStats", new HashMap<>());
            }
        }
        
        return "student/attendance";
    }

    @GetMapping("/assignments")
    public String assignments(Model model, Authentication authentication) {
        return "student/assignments";
    }
}