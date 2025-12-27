import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        System.out.println("Hello, welcome....");
        try (ServerSocket serverSocket = new ServerSocket(8001)) {
            while (true) {
                System.out.println("Server waiting for Client Request...");
                try (Socket clientSocket = serverSocket.accept()) {
                    System.out.println("Server established connection with client.");
                    DataInputStream in = new DataInputStream(clientSocket.getInputStream());
                    String msg = in.readUTF();
                    System.out.println("Message From Client: " + msg);

                    DataOutputStream out = new DataOutputStream(clientSocket.getOutputStream());
                    out.writeUTF("Server has received: " + msg);
                } catch (IOException e) {
                    System.out.println("Error in communication with client: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Error in starting server: " + e.getMessage());
        }
    }
}
