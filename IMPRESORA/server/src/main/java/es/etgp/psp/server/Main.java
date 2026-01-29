package es.etgp.psp.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    
    public static void main(String[] args) throws IOException {
        try (ServerSocket server = new ServerSocket(8888)) {
            System.out.println("Servidor escuchando en 8888");
            while (true) {
                Socket cliente = server.accept();
                System.out.println("Cliente conectado: " + cliente.getPort());
                new Thread(() -> ProcesarCliente.procesarCliente(cliente)).start();
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}