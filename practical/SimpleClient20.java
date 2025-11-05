import java.net.*;
import java.io.*;

public class SimpleClient20 {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 5000);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        out.println("Hi Server!");
        String reply = in.readLine();
        System.out.println("Server says: " + reply);

        socket.close();
    }
}
