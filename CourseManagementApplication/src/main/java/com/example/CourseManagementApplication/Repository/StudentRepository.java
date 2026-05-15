package com.example.CourseManagementApplication.Repository;

import com.example.CourseManagementApplication.Entity.Student;

import java.util.List;

public interface StudentRepository {
    static List<Student> findStudentByid(Long id) {
    }

    List<Student> findAll();

    void save(Student student);

    <T> ScopedValue<T> findByid(Long id);
}
