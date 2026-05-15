package com.example.CourseManagementApplication.Service;

import com.example.CourseManagementApplication.Entity.Course;
import com.example.CourseManagementApplication.Exception.ResourceNotFoundException;
import com.example.CourseManagementApplication.Repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {


    @Autowired
            private CourseRepository courseRepository;
    public List<Course> getAllCourse() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
       return courseRepository.findById(id).orElseThrow(
               () -> new ResourceNotFoundException("Course not found")
       );
    }

    public Course createCourse(Course course) {
        return courseRepository.save(course);

    }

    public Course updateCourse(Long id, Course course) {
       Course foundCourse = getCourseById(id);
       foundCourse.setTitle(course.getTitle());
       foundCourse.setDescription(course.getDescription());
       foundCourse.setDuration(course.getDuration());

       return courseRepository.save(foundCourse);
    }

    public void deleteCourse(Long id) {
       courseRepository.deleteById(id);
    }

    public List<Course> getAllCourses() {
    }
}
