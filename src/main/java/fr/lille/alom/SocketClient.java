package fr.lille.alom;

import java.io.IOException;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class SocketClient extends Thread {
    private final Socket socket;

    public SocketClient(Socket client) {
        super("Connection-" + client.getPort());
        this.socket = client;
    }

    public void run() {
        RequestAnalyzer analyzer = new RequestAnalyzer();
        Request r = null;
        try {
            r = new Request(socket);
            analyzer.handleRequest(r);
        } catch (CanNotCompleteTheRequestException ex) {
            try {
                if (r != null && r.out != null) {
                    r.out.write("HTTP/1.0 404 Not Found\r\n\r\n".getBytes(StandardCharsets.UTF_8));
                    r.out.write(("Error: " + ex.getMessage()).getBytes(StandardCharsets.UTF_8));
                }
            } catch (IOException ignored) {
            }
        } catch (IOException e) {
            try {
                if (r != null && r.out != null) {
                    r.out.write("HTTP/1.0 500 Internal Server Error\r\n\r\n".getBytes(StandardCharsets.UTF_8));
                    r.out.write(("IO Error: " + e.getMessage()).getBytes(StandardCharsets.UTF_8));
                }
            } catch (IOException ignored) {
            }
        } finally {
            try {
                socket.close();
            } catch (IOException ignored) {
            }
        }
    }
}
