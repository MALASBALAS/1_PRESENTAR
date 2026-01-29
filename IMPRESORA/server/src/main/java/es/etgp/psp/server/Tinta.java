package es.etgp.psp.server;

import java.io.IOException;

public class Tinta {
    private static int hojasColor = 100;
    private static int hojasBlancoyNegro = 100;

    public static synchronized int restantes(int numHojas, boolean isColor) throws IOException {
        
        // Calcular restantes
        if (isColor) {
            if (numHojas <= hojasColor) {
                hojasColor -= numHojas;
                return hojasColor;
            } else {
                return -1;
            }
        } else {
            if (numHojas <= hojasBlancoyNegro) {
                hojasBlancoyNegro -= numHojas;
                return hojasBlancoyNegro;
            } else {
                return -1;
            }
        }
    }

    // Obtener hojas restantes
    public static synchronized int obtenerHojasRestantes(boolean isColor) {
        return isColor ? hojasColor : hojasBlancoyNegro;
    }

    // Verificar tinta con hilo
    public static int verificarTintaConHilo(int numHojas, boolean isColor) throws InterruptedException {
        int[] hojaRestantes = new int[1];

        Thread hiloVerificarTinta = new Thread(() -> {
            try {
                hojaRestantes[0] = Tinta.restantes(numHojas, isColor);
            } catch (IOException e) {
                hojaRestantes[0] = -1;
            }
        });
        hiloVerificarTinta.start();
        hiloVerificarTinta.join();

        return hojaRestantes[0];
    }
}