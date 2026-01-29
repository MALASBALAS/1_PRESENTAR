package es.etgp.psp.balas;

import java.net.Socket;

import es.etgp.psp.balas.common.Conexion;
import es.etgp.psp.balas.common.Messege;

public class Cliente {

    public static final int PARAM_NOMBRE_JUGADOR = 0;
    public static final String SERVIDOR_HOST = "localhost";
    public static final int SERVIDOR_PUERTO = 8080;
    public static final int MAX_PUNTOS = 10;

    public static void main(String[] args) {
        try {
            String nombreCaballo = args[PARAM_NOMBRE_JUGADOR];

            // Conectar con el servidor
            Socket socket = new Socket(SERVIDOR_HOST, SERVIDOR_PUERTO);
            System.out.println(Messege.MSG_BIENVENIDA);

            // Enviar el nombre del jugador
            Conexion.enviar(socket, nombreCaballo);

            // Iniciar la carrera
            int puntos = 0;
            boolean carreraTerminada = false;
            
            while (!carreraTerminada) {
                // Recibir comandos del servidor
                String mensaje = Conexion.recibir(socket);
                
                if (mensaje == null) {
                    continue;
                }
                
                mensaje = mensaje.trim();
                
                // Comprobar si es una pregunta de victoria
                if (Messege.MSG_SERVIDOR_PREGUNTA_VICTORIA.equals(mensaje)) {

                    // Responder si hemos ganado
                    if (puntos >= MAX_PUNTOS) {
                        
                        // Enviar que gana y puntos
                        Conexion.enviar(socket, Messege.MSG_CLIENTE_GANA);
                        Conexion.enviar(socket, String.valueOf(puntos));
                    } else {
                        Conexion.enviar(socket, Messege.MSG_CLIENTE_PIERDE);
                    }
                } else if (Messege.MSG_CLIENTE_GANA.equals(mensaje)) {
                    
                    // El servidor verifica
                    System.out.println(String.format(Messege.MSG_GANADOR, nombreCaballo));
                    carreraTerminada = true;

                } else if (Messege.MSG_CLIENTE_PIERDE.equals(mensaje)) {
                    
                    // El servidor nos dice que perdimos
                    System.out.println(Messege.MSG_PERDER);
                    carreraTerminada = true;

                } else {
                    
                    // Es un número de casillas para avanzar
                    try {
                        
                        int avance = Integer.parseInt(mensaje);
                        
                        puntos = puntos + avance;
                        System.out.println(String.format(Messege.MSG_AVANCE_REALIZADO, avance, puntos));
                    
                    } catch (NumberFormatException e) {
                        
                    System.err.println(Messege.ERROR_MENSAJE_INVALIDO);
                    }
                }

            }

            socket.close();
            System.out.println(Messege.MSG_FIN_CARRERA);


        } catch (Exception e) {
            System.err.println(Messege.ERROR_CONEXION);
            e.printStackTrace();
        }
    }
}