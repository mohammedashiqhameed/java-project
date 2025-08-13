package SingleThreaded;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    public static void main(String[] args) {
        String host = "localhost"; // or "127.0.0.1"
        int port = 8010;

        try (Socket socket = new Socket(host, port);
             PrintWriter toServer = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            System.out.println("Connected to server");
            String serverMessage = fromServer.readLine();
            System.out.println("Server says: " + serverMessage);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
