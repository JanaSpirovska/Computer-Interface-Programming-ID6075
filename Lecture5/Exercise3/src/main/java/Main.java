import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;

public class Main {
    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        StudentWithGrades student = new StudentWithGrades("John Doe", 20, "mitov@bss.com.mk",
                Map.of("course1", 2d,"course2",3d));
        String json = mapper.writeValueAsString(student);
        System.out.println("Serialised JSON: " + json);

        StudentWithGrades deserializedStudent = mapper.readValue(json, StudentWithGrades.class);
        System.out.println("Deserialised Student name: " + deserializedStudent.getName());
        System.out.println("Deserialised Student age: " + deserializedStudent.getAge());
        System.out.println("Deserialised Student email: " + deserializedStudent.getEmail());
        System.out.println("Deserialised Student grades: ");

        for (Map.Entry<String, Double> entry : deserializedStudent.getGrades().entrySet()) {
            System.out.println("Course name:" + entry.getKey() + ", grade:" + entry.getValue());
        }
    }
}