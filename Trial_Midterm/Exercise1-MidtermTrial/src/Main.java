import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        String fileName = "FileNumber1.txt";
        long timestamp = System.currentTimeMillis();
        Path filePath = Paths.get(fileName + timestamp + ".txt");

        try {
            if (Files.exists(filePath)) {
                System.out.println("File already exists.");
            } else {
                Files.createFile(filePath);
            }
            File file = new File(fileName + timestamp + ".txt");
            System.out.println("File: " + file.getName());
            System.out.println("Is file? " + file.isFile());
            System.out.println("Is directory? " + file.isDirectory());
            System.out.println("File size: " + file.length());
            System.out.println("Modified: " + file.lastModified());
            System.out.println("Path: " + file.getPath());
            System.out.println("File read privilege: " + file.canRead());
            System.out.println("File write privilege: " + file.canWrite());
            System.out.println("File execute privilege: " + file.canExecute());
        } catch (IOException e) {
            e.printStackTrace();
        }

        String hostname = "example.com";

        try {
            InetAddress address = InetAddress.getByName(hostname);
            System.out.println("IP Address: " + address.getHostAddress());
        } catch (UnknownHostException e) {
            System.out.println("Could not find IP address for: ");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
