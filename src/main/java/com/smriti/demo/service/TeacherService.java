package com.smriti.demo.service;

import com.smriti.demo.entity.user.Teacher;
import com.smriti.demo.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private UserService userService;

    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    public Optional<Teacher> getTeacherById(Long id) {
        return teacherRepository.findById(id);
    }

    public Optional<Teacher> getTeacherByEmployeeId(String employeeId) {
        return teacherRepository.findByEmployeeId(employeeId);
    }

    public List<Teacher> getTeachersByDepartment(String department) {
        return teacherRepository.findByDepartment(department);
    }

    public Teacher createTeacher(Teacher teacher) {
        validateTeacher(teacher);
        userService.createUser(teacher);
        return teacherRepository.save(teacher);
    }

    public Teacher updateTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    public void deleteTeacher(Long id) {
        teacherRepository.deleteById(id);
    }

    public String generateEmployeeId() {
        String prefix = "EMP";
        String year = String.valueOf(java.time.Year.now().getValue());
        long count = teacherRepository.count() + 1;
        return prefix + year + String.format("%04d", count);
    }

    private void validateTeacher(Teacher teacher) {
        if (teacher.getEmployeeId() != null && teacherRepository.existsByEmployeeId(teacher.getEmployeeId())) {
            throw new RuntimeException("Employee ID already exists");
        }
    }
}