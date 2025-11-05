import java.net.*;
import java.io.*;

public class SimpleServer20 {
    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(5000);
        System.out.println("Server started...");
        Socket socket = server.accept();
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        String msg = in.readLine();
        System.out.println("Received: " + msg);
        out.println("Hello Client, message received!");

        socket.close();
        server.close();
    }
}
