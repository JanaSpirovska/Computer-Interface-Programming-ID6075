
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        // Serialisation
        StudentWithCourses student1 = new StudentWithCourses("Test Student", 20, "teststudent@example.com", List.of("course1", "course2"));

        String json = mapper.writeValueAsString(student);
        System.out.println("Serialised JSON student: " + json);

        // Deserialisation
        StudentWithCourses deserializedStudent = mapper.readValue(json, StudentWithCourses.class);
        System.out.println("Deserialised Student: " + deserializedStudent.getName());
        System.out.println("Student age: " + deserializedStudent.getAge());
        System.out.println("Student email: " + deserializedStudent.getEmail());
        student1.getCourses().forEach(course -> System.out.println(course));
    }
}