import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        Path dirPath = Paths.get("Lecture1/src");
        try {
            Stream<Path> files = Files.list(dirPath);
            if(files.findFirst().isPresent()) {
                System.out.println("Directory is not empty.");
            }
            else {
                System.out.println("Directory is empty...");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
