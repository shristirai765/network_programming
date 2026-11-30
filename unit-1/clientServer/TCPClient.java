import java.io.*;
import java.net.*;

public class TCPClient {
    public static void main(String[] args) {
        try {
            // Connect to server
            Socket socket = new Socket("localhost", 5000);

            // Send message to server
            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true);

            output.println("Hello Server!");

            System.out.println("Message sent to server.");

            // Close connection
            output.close();
            socket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}