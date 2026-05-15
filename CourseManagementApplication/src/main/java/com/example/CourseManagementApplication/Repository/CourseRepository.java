package com.example.CourseManagementApplication.Repository;

import com.example.CourseManagementApplication.Entity.Course;

import java.util.List;

public interface CourseRepository  {
    Course findById(Long courseId);

    List<Course> findAll();

    ScopedValue<Object> findByid(Long id);

    Course save(Course course);

    void deleteById(Long id);
}
