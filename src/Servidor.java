import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(12345);
            System.out.println("Servidor esperando conexiones...");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Nuevo cliente conectado");

                Thread clientThread = new Thread(new ClientHandler(clientSocket));
                clientThread.start();
            }
        } catch (IOException e) {
            System.err.println("Error");
        }
    }
}

class ClientHandler implements Runnable {
    private Socket clientSocket;

    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
    }

    @Override
    public void run() {
        int n = (int)(Math.random() * 101);
        boolean adivinado = false;
        try {
            InputStream inputStream = clientSocket.getInputStream();
            BufferedReader br = new BufferedReader(new InputStreamReader(inputStream));
            String respuesta;

            do {
                int nCliente = Integer.parseInt(br.readLine());

                if (n == nCliente) {
                    respuesta = "Número correcto";
                    adivinado = true;
                } else {
                    if (n < nCliente) {
                        respuesta = "El número es menor";
                    } else {
                        respuesta = "El número es mayor";
                    }
                }

                OutputStream outputStream = clientSocket.getOutputStream();
                PrintWriter pw = new PrintWriter(outputStream, true);
                pw.println(respuesta);
            } while(!adivinado);

            clientSocket.close();
        } catch (IOException e) {
            System.err.println("Error");
        }
    }
}
