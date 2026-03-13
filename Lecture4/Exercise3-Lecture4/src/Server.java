import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private final static int PORT = 8080;

    public static void main(String[] args) {

        try {
            ServerSocket serverSocket = new ServerSocket(PORT);
            System.out.println("Server is listening on port " + PORT);
            System.out.println("Waiting for client connection...");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Connection established with client " + clientSocket.getInetAddress());
                new Thread(() -> handleClient(clientSocket)).start();
            }
        } catch(IOException e){
            System.err.println("Server error " + e.getMessage());
        }
    }

    public static void handleClient(Socket clientSocket) {
        try {
            PrintWriter toClient = new PrintWriter(new OutputStreamWriter(clientSocket.getOutputStream()), true);
            BufferedReader fromClient = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            String messageFromClient = fromClient.readLine();
            System.out.println("Client said: " + messageFromClient);

            String reworkedMessage = messageFromClient.toUpperCase();
            toClient.println(reworkedMessage);

            clientSocket.close();

        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}