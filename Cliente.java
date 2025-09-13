import java.io.*;
import java.util.*;
import java.net.Socket;
import java.net.UnknownHostException;

public class Cliente {
    public static void main(String[] args) {
        final String DIRECCION_SERVIDOR = "localhost";
        final int PUERTO = 9090;

        try (
            Socket socketCliente = new Socket(DIRECCION_SERVIDOR, PUERTO);
            Scanner s = new Scanner(System.in);
        ) {

            System.out.println("Conexión establecida");

            PrintWriter salida = new PrintWriter(socketCliente.getOutputStream(), true);
            BufferedReader entrada = new BufferedReader(new InputStreamReader(socketCliente.getInputStream()));

            System.out.println("Escribe un mensaje para el servidor: ");
            String mensaje = s.nextLine();

            salida.println(mensaje);
            System.out.println("-> Mensaje enviado");

            String respuestaServidor = entrada.readLine();
            System.out.println("Respuesta del servidor: " + respuestaServidor);

            socketCliente.close();
            System.out.println("Conexión cerrada");
        } catch (UnknownHostException e) {
            System.err.println("No se pudo encontrar el host: " + DIRECCION_SERVIDOR);
        } catch (IOException e) {
            System.err.println("Error de entrada/salida: " + e.getMessage());
        }

        System.out.println("Conexión cerrada");

    }
}
