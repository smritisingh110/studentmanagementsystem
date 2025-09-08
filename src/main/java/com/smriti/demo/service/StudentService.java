package com.smriti.demo.service;

import com.smriti.demo.entity.user.Student;
import com.smriti.demo.entity.academic.Class;
import com.smriti.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private UserService userService;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public Optional<Student> getStudentByStudentId(String studentId) {
        return studentRepository.findByStudentId(studentId);
    }

    public List<Student> getStudentsByClass(Class studentClass) {
        return studentRepository.findByCurrentClass(studentClass);
    }

    public List<Student> getStudentsByClassId(Long classId) {
        return studentRepository.findByClassId(classId);
    }

    public List<Student> getStudentsByParentId(Long parentId) {
        return studentRepository.findByParentId(parentId);
    }

    public Student createStudent(Student student) {
        validateStudent(student);
        userService.createUser(student);
        return studentRepository.save(student);
    }

    
    public Student updateStudent(Student student) {
        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public Long getStudentCountByClass(Long classId) {
        return studentRepository.countStudentsByClassId(classId);
    }

    public String generateStudentId() {
        // Generate unique student ID (customize based on your requirements)
        String prefix = "STU";
        String year = String.valueOf(java.time.Year.now().getValue());
        long count = studentRepository.count() + 1;
        return prefix + year + String.format("%04d", count);
    }

    private void validateStudent(Student student) {
        if (student.getStudentId() != null && studentRepository.existsByStudentId(student.getStudentId())) {
            throw new RuntimeException("Student ID already exists");
        }
        if (student.getAdmissionNumber() != null && studentRepository.existsByAdmissionNumber(student.getAdmissionNumber())) {
            throw new RuntimeException("Admission number already exists");
        }
    }

    public void promoteStudentsToNextClass(Long currentClassId, Long nextClassId) {
        List<Student> students = studentRepository.findByClassId(currentClassId);
        // Implementation for promoting students would go here
        // This is a complex operation that might involve creating new academic records
    }
}