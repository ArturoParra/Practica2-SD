
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {
        final int PUERTO = 9090;

        try {
            ServerSocket socketServidor = new ServerSocket(PUERTO);

            System.out.println("Servidor iniciado. Escuchando clientes en el puerto " + PUERTO);

            while(true){
                Socket socketCliente = socketServidor.accept();
                System.out.println("Cliente conectado desde: " + socketCliente.getInetAddress());

                try(
                    BufferedReader entrada = new BufferedReader( new InputStreamReader(socketCliente.getInputStream()));
                    PrintWriter salida = new PrintWriter(socketCliente.getOutputStream(), true);
                ){

                    String mensajeCliente = entrada.readLine();
                    System.out.println("-> Mensaje recibido:" + mensajeCliente);

                    salida.println("ECO: " + mensajeCliente);
                    System.out.println("-> ECO enviado");

                    salida.close();
                    entrada.close();

                }catch(IOException e){
                    System.err.println("Error de comunicación con el cliente: " + e.getMessage());
                } finally{
                    socketCliente.close();
                    System.out.println("Cliente Desconectado");
                }
                
            }

        } catch (IOException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
            e.printStackTrace();
        }

    }
}