import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) throws Exception {

        //This configuration is necessary because Jackson doesn't handle Java 8's LocalDate type natively
        //and needs custom serialization logic to convert between JSON strings and LocalDate objects.
        //The serializer will convert dates to ISO-8601 format (like "2023-12-25")
        //and the deserializer will parse these strings back into LocalDate objects.
        ObjectMapper mapper = new ObjectMapper();
        SimpleModule module = new SimpleModule();
        module.addSerializer(LocalDate.class, new LocalDateSerialiser());
        module.addDeserializer(LocalDate.class, new LocalDateDeserialiser());
        mapper.registerModule(module);

        // Serialization
        StudentWithBirthday student = new StudentWithBirthday("John Doe", 20, "johndoe@example.com", LocalDate.now());
        String json = mapper.writeValueAsString(student);
        System.out.println("Serialized JSON: " + json);

        // Deserialization
        StudentWithBirthday deserializedStudentWithBirthday = mapper.readValue(json, StudentWithBirthday.class);
        System.out.println("Deserialized Student birthday: " + deserializedStudentWithBirthday.getBirthday());
    }
}