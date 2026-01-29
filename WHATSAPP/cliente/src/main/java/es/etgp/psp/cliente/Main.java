package es.etgp.psp.cliente;

import java.net.DatagramSocket;

public class Main {
    public static void main(String[] args) throws Exception {
        int[] ports = {8081, 8080}; // ports[0] = LOCAL_PORT, ports[1] = REMOTE_PORT
        
        // Verificar si el puerto local está disponible
        try (DatagramSocket ds = new DatagramSocket(ports[0])) {
            // Puerto disponible, mantener los valores
        } catch (Exception e) {
            // Puerto ocupado, intercambiar puertos
            int temp = ports[0];
            ports[0] = ports[1];
            ports[1] = temp;
        }

        final int LOCAL_PORT = ports[0];
        final int REMOTE_PORT = ports[1];

        System.out.println("Puerto local: " + LOCAL_PORT);
        System.out.println("Puerto remoto: " + REMOTE_PORT);
        System.out.println("Presiona 'q' para salir.");
        System.out.println();

        // Hilo Receptor
        Thread receptor = new Thread(new Receptor(LOCAL_PORT));
        receptor.setDaemon(false);
        receptor.start();

        // Hilo Enviador
        Thread enviador = new Thread(new Envio(REMOTE_PORT));
        enviador.setDaemon(false);
        enviador.start();

        // Esperar a que termine el hilo de envío (cuando el usuario presiona 'q')
        enviador.join();
        
        System.exit(0);
    }
}