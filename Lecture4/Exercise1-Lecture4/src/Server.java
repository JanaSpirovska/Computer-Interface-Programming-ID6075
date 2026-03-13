import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;


public class Server {
    private final static int PORT = 8080;
    public static void main(String[] args) {

        try {
            ServerSocket serverSocket = new ServerSocket(PORT);
            System.out.println("Server is listening on port" + PORT);
            System.out.println("Waiting for client connection...");

            Socket clientSocket = serverSocket.accept();
            System.out.println("Connection established with client " + clientSocket.getInetAddress());

            PrintWriter toClient = new PrintWriter(new OutputStreamWriter(clientSocket.getOutputStream()), true);
            BufferedReader fromClient = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            String messageFromClient = fromClient.readLine();
            System.out.println("Client said: " + messageFromClient);

            toClient.println("Hello client");

            int num1 = Integer.parseInt(fromClient.readLine());
            int num2 = Integer.parseInt(fromClient.readLine());

            System.out.println("Client sent num 1: " + num1 + " and num2: " + num2);
            int result = num1 + num2;
            toClient.println(result);
        } catch (IOException e) {
            System.err.println("Server error " + e.getMessage());
        }

    }


}

