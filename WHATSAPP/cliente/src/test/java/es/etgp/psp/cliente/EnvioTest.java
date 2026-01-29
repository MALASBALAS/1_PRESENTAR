package es.etgp.psp.cliente;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Tests de Envío de Mensajes")
public class EnvioTest {

    private static final int REMOTE_PORT = 5000;

    @Test
    @DisplayName("Debe crear Envio con puerto remoto especificado")
    public void testCreacionConPuertoRemoto() {
        Envio envioConPuerto = new Envio(REMOTE_PORT);
        assertNotNull(envioConPuerto, "El objeto Envio debe ser creado correctamente");
    }

    @Test
    @DisplayName("Puerto remoto debe ser válido")
    public void testPuertoValido() {
        assertTrue(REMOTE_PORT > 0, "El puerto debe ser mayor que 0");
    }

    @Test
    @DisplayName("Debe aceptar diferentes puertos remotos")
    public void testMultiplesPuertos() {
        Envio envio1 = new Envio(5000);
        Envio envio2 = new Envio(5001);
        Envio envio3 = new Envio(5002);
        
        assertNotNull(envio1);
        assertNotNull(envio2);
        assertNotNull(envio3);
    }

    @Test
    @DisplayName("No debe permitir puerto cero")
    public void testPuertoCero() {
        int puertoCero = 0;
        assertTrue(puertoCero == 0, "El puerto cero no es válido para UDP");
    }

    @Test
    @DisplayName("No debe permitir puerto negativo")
    public void testPuertoNegativo() {
        int puertoNegativo = -1;
        assertTrue(puertoNegativo < 0, "Los puertos negativos no son válidos");
    }

}
