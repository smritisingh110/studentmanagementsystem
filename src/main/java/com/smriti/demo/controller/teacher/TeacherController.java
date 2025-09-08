package com.smriti.demo.controller.teacher;

import com.smriti.demo.entity.user.Teacher;
import com.smriti.demo.entity.user.User;
import com.smriti.demo.entity.user.Student;
import com.smriti.demo.entity.academic.Class;
import com.smriti.demo.entity.assessment.Attendance;
import com.smriti.demo.entity.assessment.AttendanceStatus;
import com.smriti.demo.service.TeacherService;
import com.smriti.demo.service.UserService;
import com.smriti.demo.service.StudentService;
import com.smriti.demo.service.AttendanceService;
import com.smriti.demo.service.ClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Controller
@RequestMapping("/teacher")
@PreAuthorize("hasAnyAuthority('TEACHER', 'ADMIN')")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    @Autowired
    private UserService userService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private ClassService classService;

    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication authentication) {
        User user = userService.getUserByUsername(authentication.getName()).orElse(null);
        Teacher teacher = null;
        
        if (user != null) {
            teacher = teacherService.getAllTeachers().stream()
                .filter(t -> t.getUsername().equals(user.getUsername()))
                .findFirst()
                .orElse(null);
        }
        
        model.addAttribute("teacher", teacher);
        
        if (teacher != null) {
            try {
                List<Class> classes = classService.getClassesByTeacher(teacher);
                model.addAttribute("classes", classes);
            } catch (Exception e) {
                model.addAttribute("classes", List.of());
            }
        }
        
        return "teacher/dashboard";
    }

    @GetMapping("/classes")
    public String classes(Model model, Authentication authentication) {
        User user = userService.getUserByUsername(authentication.getName()).orElse(null);
        Teacher teacher = null;
        
        if (user != null) {
            teacher = teacherService.getAllTeachers().stream()
                .filter(t -> t.getUsername().equals(user.getUsername()))
                .findFirst()
                .orElse(null);
        }
        
        if (teacher != null) {
            try {
                List<Class> classes = classService.getClassesByTeacher(teacher);
                model.addAttribute("classes", classes);
            } catch (Exception e) {
                model.addAttribute("classes", List.of());
            }
        }
        
        return "teacher/classes";
    }

    @GetMapping("/classes/{classId}/students")
    public String classStudents(@PathVariable Long classId, Model model) {
        try {
            List<Student> students = studentService.getStudentsByClassId(classId);
            Class studentClass = classService.getClassById(classId).orElse(null);
            
            model.addAttribute("students", students);
            model.addAttribute("studentClass", studentClass);
        } catch (Exception e) {
            model.addAttribute("students", List.of());
            model.addAttribute("studentClass", null);
        }
        
        return "teacher/class-students";
    }

    @GetMapping("/attendance")
    public String attendanceForm(Model model, Authentication authentication) {
        User user = userService.getUserByUsername(authentication.getName()).orElse(null);
        Teacher teacher = null;
        
        if (user != null) {
            teacher = teacherService.getAllTeachers().stream()
                .filter(t -> t.getUsername().equals(user.getUsername()))
                .findFirst()
                .orElse(null);
        }
        
        if (teacher != null) {
            try {
                List<Class> classes = classService.getClassesByTeacher(teacher);
                model.addAttribute("classes", classes);
            } catch (Exception e) {
                model.addAttribute("classes", List.of());
            }
        }
        
        model.addAttribute("today", LocalDate.now());
        return "teacher/attendance-form";
    }

    @GetMapping("/attendance/{classId}")
    public String markAttendance(@PathVariable Long classId, 
                               @RequestParam(required = false) String date,
                               Model model) {
        LocalDate attendanceDate = date != null ? LocalDate.parse(date) : LocalDate.now();
        
        try {
            Class studentClass = classService.getClassById(classId).orElse(null);
            List<Student> students = studentService.getStudentsByClassId(classId);
            List<Attendance> existingAttendance = attendanceService.getClassAttendanceForDate(classId, attendanceDate);
            
            model.addAttribute("students", students);
            model.addAttribute("studentClass", studentClass);
            model.addAttribute("attendanceDate", attendanceDate);
            model.addAttribute("existingAttendance", existingAttendance);
        } catch (Exception e) {
            model.addAttribute("students", List.of());
            model.addAttribute("studentClass", null);
            model.addAttribute("attendanceDate", attendanceDate);
            model.addAttribute("existingAttendance", List.of());
        }
        
        return "teacher/mark-attendance";
    }

    @PostMapping("/attendance/{classId}")
    public String submitAttendance(@PathVariable Long classId,
                                 @RequestParam String date,
                                 @RequestParam Map<String, String> attendanceData,
                                 RedirectAttributes redirectAttributes) {
        try {
            LocalDate attendanceDate = LocalDate.parse(date);
            Class studentClass = classService.getClassById(classId).orElse(null);
            List<Student> students = studentService.getStudentsByClassId(classId);
            
            // Process attendance data
            Map<Long, AttendanceStatus> attendanceMap = new HashMap<>();
            for (Student student : students) {
                String statusStr = attendanceData.get("attendance_" + student.getId());
                AttendanceStatus status = statusStr != null ? 
                    AttendanceStatus.valueOf(statusStr) : AttendanceStatus.ABSENT;
                attendanceMap.put(student.getId(), status);
            }
            
            attendanceService.markClassAttendance(students, studentClass, attendanceDate, attendanceMap);
            redirectAttributes.addFlashAttribute("success", "Attendance marked successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error marking attendance: " + e.getMessage());
        }
        
        return "redirect:/teacher/attendance/" + classId + "?date=" + date;
    }

    @GetMapping("/gradebook")
    public String gradebook(Model model, Authentication authentication) {
        User user = userService.getUserByUsername(authentication.getName()).orElse(null);
        Teacher teacher = null;
        
        if (user != null) {
            teacher = teacherService.getAllTeachers().stream()
                .filter(t -> t.getUsername().equals(user.getUsername()))
                .findFirst()
                .orElse(null);
        }
        
        if (teacher != null) {
            try {
                List<Class> classes = classService.getClassesByTeacher(teacher);
                model.addAttribute("classes", classes);
                model.addAttribute("subjects", teacher.getSubjects());
            } catch (Exception e) {
                model.addAttribute("classes", List.of());
                model.addAttribute("subjects", List.of());
            }
        }
        
        return "teacher/gradebook";
    }
}