import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;

public class Cliente {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 12345);
            System.out.println("Conexión establecida con el servidor");

            OutputStream outputStream = socket.getOutputStream();
            PrintWriter pw = new PrintWriter(outputStream, true);
            
        } catch(IOException e) {
            System.err.println("Error");
        }
    }
}
