package es.etgp.psp.server;

import java.io.IOException;
import java.net.Socket;

public class ProcesarCliente {

    public static void procesarCliente(Socket cliente) {
        try {
            int numHojas[] = new int[1];
            boolean isColor[] = new boolean[1];

            // HILO: Leer hojas
            Thread t1 = new Thread(() -> {
                try {
                    numHojas[0] = Integer.parseInt(Conexion.leer(cliente));
                } catch (NumberFormatException | IOException e) {
                    numHojas[0] = -999;
                }
            });
            t1.start();
            t1.join();

            if (numHojas[0] == -999) {
                Conexion.enviar(cliente, "KO_leer_hojas");
                cliente.close();
                return;
            }

            // HILO: Leer color
            Thread t2 = new Thread(() -> {
                try {
                    isColor[0] = Boolean.parseBoolean(Conexion.leer(cliente));
                } catch (IOException e) {
                    numHojas[0] = -999;
                }
            });
            t2.start();
            t2.join();

            if (numHojas[0] == -999) {
                Conexion.enviar(cliente, "KO_leer_color");
                cliente.close();
                return;
            }

            // HILO: Validar
            Thread t3 = new Thread(() -> {
                if (numHojas[0] <= 0) {
                    // Validación fallida
                } else {
                    // Validación exitosa
                }
            });
            t3.start();
            t3.join();

            if (numHojas[0] <= 0) {
                Conexion.enviar(cliente, "KO_numhojas_invalido");
                cliente.close();
                return;
            }

            // HILO: Verificar tinta
            int[] hojaRestantes = new int[1];
            hojaRestantes[0] = -2;
            Thread t4 = new Thread(() -> {
                try {
                    hojaRestantes[0] = Tinta.verificarTintaConHilo(numHojas[0], isColor[0]);
                } catch (InterruptedException e) {
                    hojaRestantes[0] = -2;
                }
            });
            t4.start();
            t4.join();

            if (hojaRestantes[0] == -1) {
                String tipoTinta = isColor[0] ? "color" : "blancoynegro";
                int hojasDisponibles = Tinta.obtenerHojasRestantes(isColor[0]);
                Conexion.enviar(cliente, "KO_tinta_insuficiente_" + tipoTinta + "_" + hojasDisponibles);
                cliente.close();
                return;
            }

            if (hojaRestantes[0] == -2) {
                Conexion.enviar(cliente, "KO_error_tinta");
                cliente.close();
                return;
            }

            // HILO: Calcular precio
            String[] resultado = new String[1];
            resultado[0] = null;
            Thread t5 = new Thread(() -> {
                try {
                    resultado[0] = Color.calcularConHilo(numHojas[0], isColor[0]);
                } catch (InterruptedException e) {
                    resultado[0] = null;
                }
            });
            t5.start();
            t5.join();

            if (resultado[0] == null) {
                Conexion.enviar(cliente, "KO_error_precio");
                cliente.close();
                return;
            }

            // HILO: Enviar respuesta
            Thread t6 = new Thread(() -> {
                try {
                    int hojasRestantes = Tinta.obtenerHojasRestantes(isColor[0]);
                    Conexion.enviar(cliente, "OK_" + resultado[0] + "_" + hojasRestantes);
                } catch (IOException e) {
                    // Error al enviar
                }
            });
            t6.start();
            t6.join();

            cliente.close();
        } catch (IOException | InterruptedException e) {
            try {
                Conexion.enviar(cliente, "KO_error_general");
            } catch (IOException ex) {
                // No se pudo enviar error
            }
        }
    }
}