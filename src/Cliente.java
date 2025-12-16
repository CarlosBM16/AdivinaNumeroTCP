import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 12345);
            System.out.println("Conexión establecida con el servidor");

            PrintWriter pw = new PrintWriter(
                socket.getOutputStream(), true);
            BufferedReader br = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

            Scanner sc = new Scanner(System.in);
            String mensaje;

            while (true) {
                System.out.print("Introduce un número: ");
                pw.println(sc.nextInt());

                mensaje = br.readLine();
                System.out.println("Servidor: " + mensaje);

                if (mensaje.equals("Número correcto")) {
                    mensaje = br.readLine(); // ¿Quieres jugar otra vez?
                    System.out.println("Servidor: " + mensaje);

                    String opcion = sc.next();
                    pw.println(opcion);

                    if (!opcion.equalsIgnoreCase("y")) {
                        break;
                    }
                }
            }

            socket.close();
            sc.close();
        } catch(IOException e) {
            System.err.println("Error en el cliente");
        }
    }
}