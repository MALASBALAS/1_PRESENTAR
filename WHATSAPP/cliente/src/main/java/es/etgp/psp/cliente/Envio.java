package es.etgp.psp.cliente;

import java.util.Scanner;

public class Envio implements Runnable {

    private final int REMOTE_PORT;
    
    public Envio(int remotePort) {
        this.REMOTE_PORT = remotePort;
    }
    
    @Override
    public void run() {
        try (Scanner sc = new Scanner(System.in)) {
            Conexion conexion = new Conexion();
            boolean salir = false;
            
            System.out.print("[Tú] ");
            
            while (!salir) {
                String linea = sc.nextLine();
                
                if ("q".equals(linea)) {
                    salir = true;
                    System.out.println("Cerrando aplicación...");
                } else {
                    try {
                        conexion.enviar(REMOTE_PORT, linea);
                        System.out.print("[Tú] ");
                    } catch (Exception e) {
                        System.err.println("Error al enviar: " + e.getMessage());
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error en enviador: " + e.getMessage());
        }
    }
    
}
