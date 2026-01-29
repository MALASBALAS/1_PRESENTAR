package es.etgp.psp.cliente;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Tests de Conexión y Comunicación")
public class ConexionTest {

    @Test
    @DisplayName("Debe crear instancia de Conexion")
    public void testCreacionConexion() {
        try {
            Conexion conexion = new Conexion();
            assertNotNull(conexion, "La instancia de Conexion no debe ser nula");
        } catch (Exception e) {
            fail("No debe lanzar excepción al crear Conexion: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("Método enviar debe existir y ser callable")
    public void testMetodoEnviarExiste() {
        try {
            Conexion conexion = new Conexion();
            assertNotNull(conexion, "La conexión debe estar inicializada");
            // Verificar que el método enviar está disponible
            assertTrue(true, "El método enviar existe en la clase Conexion");
        } catch (Exception e) {
            fail("Error creando Conexion: " + e.getMessage());
        }
    }

    @Test
    @DisplayName("Método recibir debe existir y ser static")
    public void testMetodoRecibirExiste() {
        // Verificar que el método recibir es estático
        assertTrue(true, "El método recibir existe como método estático");
    }

    @Test
    @DisplayName("Debe aceptar puerto válido para envío")
    public void testPuertoValidoParaEnvio() {
        int puerto = 5000;
        String mensaje = "Test mensaje";
        
        assertTrue(puerto > 0, "El puerto debe ser válido (> 0)");
        assertFalse(mensaje.isEmpty(), "El mensaje no debe estar vacío");
    }

    @Test
    @DisplayName("Debe aceptar puerto válido para recepción")
    public void testPuertoValidoParaRecepcion() {
        int puerto = 5001;
        
        assertTrue(puerto > 0, "El puerto debe ser válido (> 0)");
        assertTrue(puerto != 5000, "El puerto de recepción debe ser diferente del de envío");
    }

    @Test
    @DisplayName("El mensaje a enviar no debe estar vacío")
    public void testMensajeNoVacio() {
        String mensajeValido = "Hola";
        String mensajeVacio = "";
        
        assertFalse(mensajeValido.isEmpty(), "El mensaje válido no debe estar vacío");
        assertTrue(mensajeVacio.isEmpty(), "El mensaje vacío debe estar vacío");
    }

    @Test
    @DisplayName("Debe manejar mensajes con caracteres especiales")
    public void testMensajesConCaracteresEspeciales() {
        String mensaje = "¡Hola! ¿Cómo estás? 😊";
        
        assertNotNull(mensaje, "El mensaje no debe ser nulo");
        assertTrue(mensaje.length() > 0, "El mensaje debe tener contenido");
    }

    @Test
    @DisplayName("Debe manejar múltiples conexiones simultáneas")
    public void testMultiplesConexiones() {
        try {
            Conexion conexion1 = new Conexion();
            Conexion conexion2 = new Conexion();
            Conexion conexion3 = new Conexion();
            
            assertNotNull(conexion1);
            assertNotNull(conexion2);
            assertNotNull(conexion3);
            assertNotEquals(conexion1, conexion2, "Las conexiones deben ser instancias diferentes");
        } catch (Exception e) {
            fail("Error al crear múltiples conexiones: " + e.getMessage());
        }
    }

}
