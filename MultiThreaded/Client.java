package MultiThreaded;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

public class Client {

    // Counter to number clients
    private static AtomicInteger clientCounter = new AtomicInteger(1);

    public Runnable getRunnable(int clientId) {
        return () -> {
            int port = 8010;
            String host = "localhost";
            try {
                InetAddress address = InetAddress.getByName(host);
                try (
                    Socket socket = new Socket(address, port);
                    PrintWriter toSocket = new PrintWriter(socket.getOutputStream(), true);
                    BufferedReader fromSocket = new BufferedReader(new InputStreamReader(socket.getInputStream()))
                ) {
                    toSocket.println("Hello from Client " + clientId);
                    String line = fromSocket.readLine();
                    System.out.println("📩 Client " + clientId + " got: " + line);
                }
            } catch (IOException e) {
                System.out.println("⚠ Client " + clientId + ": Server not available, connection refused.");
            }
        };
    }

    public static void main(String[] args) {
        Client client = new Client();
        int totalClients = 55;

        for (int i = 1; i <= totalClients; i++) {
            Thread thread = new Thread(client.getRunnable(i));
            thread.start();
        }
    }
}
