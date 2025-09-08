package com.smriti.demo.repository;

import com.smriti.demo.entity.academic.Class;
import com.smriti.demo.entity.user.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClassRepository extends JpaRepository<Class, Long> {

    List<Class> findByClassTeacher(Teacher classTeacher);

    List<Class> findByGradeLevel(Integer gradeLevel);

    List<Class> findByClassName(String className);

    List<Class> findByClassNameAndSection(String className, String section);
}
