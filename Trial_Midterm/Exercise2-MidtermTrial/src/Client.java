import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    private static final String SERVER_ADDRESS = "localhost"l;
    private static final int SERVER_PORT = 8080;

    public static void main(String[] args) {
        Socket clientSocket = null;
        PrintWriter outputToServer = null;
        BufferedReader inputFromServer = null;
        BufferedReader userInput = null;

        try {
            System.out.println("Starting server at: " + SERVER_ADDRESS + ":" + SERVER_PORT + "...");
            clientSocket = new Socket(SERVER_ADDRESS, SERVER_PORT);
            System.out.println("Client connected.");

        outputToServer = new PrintWriter(new OutputStreamWriter(clientSocket.getOutputStream()), true);
        inputFromServer = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        userInput = new BufferedReader(new InputStreamReader(System.in));


        }

    }
}
