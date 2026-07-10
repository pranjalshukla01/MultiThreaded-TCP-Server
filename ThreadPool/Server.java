import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {

    private final ExecutorService threadPool;

    public Server(int poolSize) {
        threadPool = Executors.newFixedThreadPool(poolSize);
    }

    public void handleClient(Socket clientSocket) {

        System.out.println(
                "Handling client " + clientSocket.getInetAddress() +
                " on " + Thread.currentThread().getName());

        try (
                Socket socket = clientSocket;
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
        ) {

            out.println("Hello from server!");

            System.out.println("Response sent to " + socket.getInetAddress());

        } catch (IOException e) {
            System.out.println("Error handling client:");
            e.printStackTrace();
        }

        System.out.println("Client disconnected.\n");
    }

    public void start(int port) {

        try (ServerSocket serverSocket = new ServerSocket(port)) {

            System.out.println("====================================");
            System.out.println("Server is listening on port " + port);
            System.out.println("====================================");

            while (true) {

                System.out.println("Waiting for client...");

                Socket clientSocket = serverSocket.accept();

                System.out.println(
                        "Client connected from "
                                + clientSocket.getInetAddress()
                                + ":" + clientSocket.getPort());

                threadPool.execute(() -> handleClient(clientSocket));
            }

        } catch (IOException e) {
            System.out.println("Server error:");
            e.printStackTrace();
        } finally {
            threadPool.shutdown();
        }
    }

    public static void main(String[] args) {

        int port = 8010;      
        int poolSize = 100;

        Server server = new Server(poolSize);
        server.start(port);
    }
}