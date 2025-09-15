package fr.lille.alom;

import java.io.IOException;

/**
 * Hello world!
 */
public class App {

    public static void main(String[] args) throws IOException {
        int port = 8080;
        ServletFactory.getInstance().registerServlet("hello", new HelloWorldServlet());
        SocketServer socketServer = new SocketServer(port);
        socketServer.start();
        System.out.println("Listening on http://localhost:" + port);
    }
}
