import java.io.*;
import java.net.*;
import java.time.LocalTime;

public class Server {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(5000)) {
            System.out.println("Server started. Waiting for client...");

            Socket socket = serverSocket.accept();
            System.out.println("Client connected.");

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            String msg;
            while ((msg = in.readLine()) != null) {
                System.out.println("Client: " + msg);
                out.println(reply(msg));
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static String reply(String msg) {
        msg = msg.toLowerCase();

        if (msg.contains("hi") || msg.contains("hello"))
            return "Hello! How can I help you?";

        if (msg.contains("time"))
            return "Current time: " + LocalTime.now().withNano(0);

        if (msg.contains("bye"))
            return "Goodbye!";

        return "I didn't understand that.";
    }
}
