package com.example.CourseManagementApplication.Controller;

import com.example.CourseManagementApplication.Entity.Student;
import com.example.CourseManagementApplication.Service.StudentService;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;


@RestController
@RequestMapping("/students")
public class StudentController {
    private static final Logger logger = (Logger) LoggerFactory.getLogger(StudentController.class);

    @Autowired
    private StudentService studentService;

    @GetMapping
    public List<Student> getAllStudents() {
        return StudentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public List<Student> getStudentById(@PathVariable Long id) {
        logger.info("Get student by student id");
        return studentService.getStudentById(id);
    }


   @PostMapping
    public Student createStudent(@RequestBody Student student) {
        System.out.println("Here");
        return studentService.createStudent(student);
    }


    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }


    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }

    @PostMapping("/{studentId}/courses/{courseId}")
    public Student enrollStudentToCourse(@PathVariable Long studentId, @PathVariable Long courseId) {
        return studentService.enrollStudentToCourse(studentId, courseId);
    }

    @DeleteMapping("/{studentId}/courses/{courseId}")
    public Student RemoveStudentFromCourse(@PathVariable Long studentId, @PathVariable Long courseId) {
        return studentService.removeStudentFromCourse(studentId, courseId);
    }




}
