import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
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
            System.err.println("Error en el servidor");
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
        boolean adivinado = false;
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter pw = new PrintWriter(clientSocket.getOutputStream(), true);

            boolean seguirJugando = true;

            while (seguirJugando) {
                int n = (int)(Math.random() * 100) + 1;
                while(!adivinado) {
                    String linea = br.readLine();
                    if (linea == null) break;
                    int nCliente = Integer.parseInt(linea);

                    if (n == nCliente) {
                        pw.println("Número correcto");
                        adivinado = true;
                    } else {
                        if (n < nCliente) {
                            pw.println("El número es menor");
                        } else {
                            pw.println("El número es mayor");
                        }
                    }
                }

                pw.println("¿Quieres seguir jugando (y/n)?");
                String respuesta = br.readLine();

                if (!respuesta.equalsIgnoreCase("y")) {
                    seguirJugando = false;
                }
            }
            

            clientSocket.close();
            System.out.println("Cliente desconectado");
        } catch (IOException e) {
            System.err.println("Error en el servidor");
        }
    }
}
