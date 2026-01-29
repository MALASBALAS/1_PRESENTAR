package es.etgp.psp.cliente;

public class Receptor implements Runnable {

    private final int LOCAL_PORT;
    
    public Receptor(int localPort) {
        this.LOCAL_PORT = localPort;
    }
    
    @Override
    public void run() {
        while (true) {
            try {
                String mensaje = Conexion.recibir(LOCAL_PORT);
                // Limpiar la línea actual y saltar línea
                System.out.print("\r                                        \r");
                System.out.println("[Servidor] " + mensaje);
                System.out.print("[Tú] ");
            } catch (Exception e) {
                System.err.println("Error en receptor: " + e.getMessage());
            }
        }
    }
    
}
