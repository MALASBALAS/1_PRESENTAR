package es.etgp.psp.balas.utils;

import java.io.IOException;

import es.etgp.psp.balas.common.Conexion;
import es.etgp.psp.balas.common.Messege;
import lombok.Data;

@Data
public class Carrera implements Runnable {

    // TODO: MAXJUGADORES en Server.java
    public static final int MAXJUGADORES = 4;
    public static final int MAXPUNTOS = 10;
    public static final int MAXPUNTOSAVANZAR = 10;
    public static final int WAIT_HILO = 10;

    private Jugador[] jugadores;
    private boolean ganadorEncontrado;

    public Carrera(Jugador[] jugadores) {
        this.jugadores = jugadores;
        this.ganadorEncontrado = false;
    }


    @Override
    public void run() {
        try {
            System.out.println(Messege.MSG_CARRERA_INICIADA);
            
            

            // Iniciar la carrera
            while (!ganadorEncontrado) {
                Thread.sleep(WAIT_HILO);

                // Seleccionar un jugador aleatoriamente para avanzar
                int jugadorQueAvanza = Aleatorio.getRandomInt(MAXJUGADORES);

            
                // Avanzar el jugador seleccionado
                int avance = avanzar(jugadorQueAvanza);
                System.out.printf(Messege.MSG_AVANCE + "%n", jugadorQueAvanza, avance);
                
                // Comprobar si el jugador ha ganado
                String respuesta = comprobarGanador(jugadores[jugadorQueAvanza]);
                if (respuesta != null && Messege.MSG_CLIENTE_GANA.equals(respuesta) && jugadores[jugadorQueAvanza].getPuntos() >= MAXPUNTOS){
                    enviarResultados(jugadores[jugadorQueAvanza]);
                    ganadorEncontrado = true;
                    System.out.printf(Messege.MSG_GANADOR + "%n", jugadores[jugadorQueAvanza].getNombre());
                }
            }

        } catch (IOException e) {
            System.err.println(Messege.ERROR_CONEXION);
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println(Messege.ERROR_HILO_INTERRUMPIDO);
        }
    }




    public void insertarNombre(Jugador jugador, int idJugador) throws IOException {
        jugador.setNombre(Conexion.recibir(jugador.getSocket()).trim());
    }
    
    

    public int avanzar(int jugadorQueAvanza) throws IOException {
        // Validación para evitar índice fuera de rango
        if (jugadorQueAvanza < 0 || jugadorQueAvanza >= jugadores.length) {
            System.err.println(String.format(Messege.ERROR_INDICE_INVALIDO, jugadorQueAvanza, jugadores.length));
            jugadorQueAvanza = jugadorQueAvanza % jugadores.length;
        }
        
        int avance = Aleatorio.getRandomInt(MAXPUNTOSAVANZAR) + 1; // +1 para que no sea 0
        Jugador jugador = jugadores[jugadorQueAvanza];
        
        // Enviar el comando de avance al cliente: [ID_CABALLO, X]
        Conexion.enviar(jugador.getSocket(), String.valueOf(avance));
        
        return avance;
    }

    // TODO: Cambiar a Jugador.java
    public String comprobarGanador(Jugador j) throws IOException {
        // Enviar la pregunta: [ID_CABALLO, U_WIN?]
        Conexion.enviar(j.getSocket(), Messege.MSG_SERVIDOR_PREGUNTA_VICTORIA);
        
        // Recibir la respuesta del cliente (WIN o LOSE)
        String respuesta = Conexion.recibir(j.getSocket());
        
        // Validar que la respuesta no sea null
        if (respuesta == null) {
            System.err.println(String.format(Messege.ERROR_NO_RESPUESTA_CLIENTE, j.getNombre()));
            return null;
        }
        
        respuesta = respuesta.trim().toUpperCase();
        
        // Si el cliente dice que ganó, recibir sus puntos también
        if (Messege.MSG_CLIENTE_GANA.equals(respuesta)) {
            // El cliente nos envía sus puntos
            String puntosStr = Conexion.recibir(j.getSocket());
            if (puntosStr != null) {
                puntosStr = puntosStr.trim();
                try {
                    int puntos = Integer.parseInt(puntosStr);
                    j.setPuntos(puntos);
                } catch (NumberFormatException e) {
                    // Si no es un número, mantener los puntos actuales
                }
            }
        }
        
        return respuesta;
    }

    

    public void enviarResultados(Jugador ganador) throws IOException {
        
        for (Jugador j : jugadores) {
            if (j == ganador) {
                // Enviar mensaje de victoria al ganador
                Conexion.enviar(j.getSocket(), Messege.MSG_CLIENTE_GANA);
            } else {
                // Enviar mensaje de derrota a los demás
                Conexion.enviar(j.getSocket(), Messege.MSG_CLIENTE_PIERDE);
            }
        }
    }
}
