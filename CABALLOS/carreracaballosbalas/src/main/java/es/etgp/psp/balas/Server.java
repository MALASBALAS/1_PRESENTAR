package es.etgp.psp.balas;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

import es.etgp.psp.balas.common.Messege;
import es.etgp.psp.balas.utils.Carrera;
import es.etgp.psp.balas.utils.Jugador;

public class Server {
    
    public static final int PUERTO = 8080;
    public static final int MAXJUGADORES = 4;
    
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(PUERTO);
            System.out.println(String.format(Messege.MSG_PUERTO, PUERTO));
            System.out.println(Messege.MSG_BIENVENIDA);
            System.out.println(Messege.MSG_ESPERANDO_JUGADORES);
            
            List<Jugador> jugadores = new ArrayList<>();
            
            // Esperar a que se conecten los jugadores
            while (jugadores.size() < MAXJUGADORES) {
                Socket socketCliente = serverSocket.accept();
                java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.InputStreamReader(socketCliente.getInputStream()));
                String nombre = reader.readLine();
                if (nombre == null || nombre.trim().isEmpty()) {
                    nombre = "Jugador" + (jugadores.size() + 1);
                }
                Jugador jugador = new Jugador(socketCliente, nombre, 0);
                jugadores.add(jugador);
                System.out.printf(Messege.MSG_JUGADOR_CONECTADO + "%n", jugador.getNombre());
            }
            
            System.out.println(Messege.MSG_TODOS_JUGADORES_CONECTADOS);
            
            // Convertir la lista a array
            Jugador[] arrayJugadores = jugadores.toArray(new Jugador[0]);
            
            // Crear e iniciar la carrera
            Carrera carrera = new Carrera(arrayJugadores);
            Thread threadCarrera = new Thread(carrera);
            threadCarrera.start();
            
            // Esperar a que termine la carrera
            threadCarrera.join();
            
            System.out.println(Messege.MSG_FIN_CARRERA);
            serverSocket.close();
            
        } catch (Exception e) {
            System.err.println();
            System.err.printf(Messege.ERROR_CONEXION, e.getMessage());
            e.printStackTrace();
        }
    }
}