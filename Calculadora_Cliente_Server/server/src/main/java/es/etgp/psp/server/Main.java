package es.etgp.psp.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    public static void main(String[] args) throws IOException {

        final int PUERTO = 8888;

        try (ServerSocket server = new ServerSocket(PUERTO)) {
            System.out.println("Servidor escuchando en " + PUERTO );

            while (true){
            // Aquí se gestiona la petición del cliente.
            try ( Socket cliente = server.accept()) {
                
                System.err.println("Cliente conectado, su puerto es: " + cliente.getPort());

                int num1 = Integer.parseInt(Conexion.leer(cliente));
                String op = Conexion.leer(cliente);
                int num2 = Integer.parseInt(Conexion.leer(cliente));

                System.out.println("Número 1: " + num1);
                System.out.println("Operación: " + op);
                System.out.println("Número 2: " + num2);

                String resultado = Calculadora.calcular( num1, op, num2 );

                Conexion.enviar(cliente, resultado);

                // Cierro el socket
                cliente.close();
            } catch (IOException e) {
                System.err.println("Error en la conexión con el cliente: " + e.getMessage());
            }
        }
        } catch (IOException e) {
            System.err.println("Error en cliente: " + e.getMessage());
        }
    }
}