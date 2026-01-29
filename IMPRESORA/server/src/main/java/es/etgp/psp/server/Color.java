package es.etgp.psp.server;

import java.io.IOException;

public class Color {

    public static String calcular(int numHojas, boolean color) throws IOException {
        String resultado;

        if (color) {
            resultado = String.valueOf(numHojas * 1.0);
        } else {
            resultado = String.valueOf(numHojas * 0.5);
        }
        
        return resultado;
    }

    public static String calcularConHilo(int numHojas, boolean color) throws InterruptedException {
        String[] resultado = new String[1];

        // Crear hilo para calcular el precio
        Thread hiloCalcular = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    resultado[0] = Color.calcular(numHojas, color);
                } catch (IOException e) {
                }
            }
        });
        hiloCalcular.start();
        hiloCalcular.join();

        return resultado[0];
    }
}