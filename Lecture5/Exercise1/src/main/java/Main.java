import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {
    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        // Serialization
        Student student = new Student("John Doe", 20, "johndoe@example.com");
        String json = mapper.writeValueAsString(student);
        System.out.println("Serialised JSON: " + json);

        // Deserialization
        Student deserializedStudent = mapper.readValue(json, Student.class);
        System.out.println("Deserialised Student: " + deserializedStudent.getName());
        System.out.println("Student age: " + deserializedStudent.getAge());
        System.out.println("Student email: " + deserializedStudent.getEmail());

    }
}