package fr.lille.alom;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;


public class SocketServer extends Thread {
    private final int port;
    private ServerSocket serverSocket;

    public SocketServer(int port) {
        this.port = port;
    }

    @Override
    public void run() {
        try {
            serverSocket = new ServerSocket(port);
            while (!isInterrupted()) {
                Socket socket = serverSocket.accept();
                new SocketClient(socket).start();
            }
        } catch (IOException e) {
        } finally {
            if (serverSocket != null) {
                try { serverSocket.close(); } catch (IOException ignored) {}
            }
        }
    }
}
