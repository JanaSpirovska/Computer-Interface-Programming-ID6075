package com.example.CourseManagementApplication.Service;

import com.example.CourseManagementApplication.Entity.Course;
import com.example.CourseManagementApplication.Entity.Student;
import com.example.CourseManagementApplication.Exception.ResourceNotFoundException;
import com.example.CourseManagementApplication.Repository.CourseRepository;
import com.example.CourseManagementApplication.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private CourseRepository courseRepository;

    public static Object enrollStudentInCourse(Long courseId) {
    }

    public static void unrollStudentFromCourse(Long courseId, Long studentId) {
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();

    }
    public List<Student> getStudentById(Long id) {
        return StudentRepository.findStudentByid(id).orElseThrow(
                () -> new ResourceNotFoundException("Student not found")
        );
    }

    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, Student student) {
        Student fondStudent = studentRepository.findByid(id).orElseThrow(
                () -> ResourceNotFoundException("Student not found");
        );
        foundStudent.setFirstName(student.getFirstName());
        foundStudent.setLastName(student.getLastName());
        foundStudent.setEmail(student.getEmail());

        studentRepository.save(foundStudent);
    }

    public void deleteStudent(Long id) {
        return studentRepository.deleteById(id);
    }

    public Student enrollStudentToCourse(Long studentId, Long courseId) {
        Student student = getStudentById(studentId);
        Course course = courseRepository.findById(courseId).orElseThrow(
                () -> new ResourceNotFoundException("Course not found")
        );
        student.getCourses().add(course);
        return studentRepository.save(student);
    }

    public void RemoveStudentFromCourse(Long studentId, Long courseId) {
        Student student = getStudentById(studentId);
        Course course = courseRepository.findById(courseId).orElseThrow(
                () -> new ResourceNotFoundException("Course not found")
        );
        student.getCourses().remove(course);
        return studentRepository.save(student);
    }

    public Student removeStudentFromCourse(Long studentId, Long courseId) {
    }
}
