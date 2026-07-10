import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;




public class Client {
    public static void run() throws UnknownHostException, IOException {
        String serverAddress = "localhost";
        int port = 1024;
        InetAddress serverInetAddress = InetAddress.getByName("localhost");
        Socket socket = new Socket(serverInetAddress, port);
        PrintWriter toSocket = new PrintWriter(socket.getOutputStream());
        BufferedReader fromSocket = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        toSocket.println("Hello from client");
        String response = fromSocket.readLine();
        System.out.println("Response from server: " + response);
        toSocket.close();
        fromSocket.close();
        socket.close();

    }
    public static void main(String[] args) {
       try{
        Client client = new Client();
        client.run();


       }catch(Exception ex){
           ex.printStackTrace();
       }
}
}