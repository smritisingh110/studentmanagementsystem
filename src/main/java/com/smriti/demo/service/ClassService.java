package com.smriti.demo.service;

import com.smriti.demo.entity.academic.Class;
import com.smriti.demo.entity.user.Teacher;
import com.smriti.demo.repository.ClassRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ClassService {

    @Autowired
    private ClassRepository classRepository;

    public List<Class> getAllClasses() {
        return classRepository.findAll();
    }

    public Optional<Class> getClassById(Long id) {
        return classRepository.findById(id);
    }

    public List<Class> getClassesByTeacher(Teacher teacher) {
        return classRepository.findByClassTeacher(teacher);
    }

    public Class createClass(Class studentClass) {
        return classRepository.save(studentClass);
    }

    public Class updateClass(Class studentClass) {
        return classRepository.save(studentClass);
    }

    public void deleteClass(Long id) {
        classRepository.deleteById(id);
    }

    public List<Class> getClassesByGradeLevel(Integer gradeLevel) {
        return classRepository.findByGradeLevel(gradeLevel);
    }
}