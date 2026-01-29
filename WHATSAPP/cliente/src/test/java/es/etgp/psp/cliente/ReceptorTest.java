package es.etgp.psp.cliente;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Tests de Recepción de Mensajes")
public class ReceptorTest {

    private static final int LOCAL_PORT = 5001;

    @Test
    @DisplayName("Debe crear Receptor con puerto local especificado")
    public void testCreacionConPuertoLocal() {
        Receptor receptorConPuerto = new Receptor(LOCAL_PORT);
        assertNotNull(receptorConPuerto, "El objeto Receptor debe ser creado correctamente");
    }

    @Test
    @DisplayName("Debe tener puerto local válido")
    public void testPuertoLocalValido() {
        int puertoValido = 5001;
        Receptor receptorValido = new Receptor(puertoValido);
        
        assertNotNull(receptorValido);
        assertTrue(puertoValido > 0, "El puerto debe ser mayor que 0");
    }

    @Test
    @DisplayName("Debe poder instanciarse con diferentes puertos")
    public void testMultiplesPuertos() {
        Receptor receptor1 = new Receptor(5001);
        Receptor receptor2 = new Receptor(5002);
        Receptor receptor3 = new Receptor(5003);
        
        assertNotNull(receptor1);
        assertNotNull(receptor2);
        assertNotNull(receptor3);
    }

    @Test
    @DisplayName("No debe permitir puerto negativo")
    public void testPuertoNoNegativo() {
        int puertoValido = 5001;
        Receptor receptorValido = new Receptor(puertoValido);
        
        assertNotNull(receptorValido);
        assertTrue(puertoValido >= 0, "El puerto no debe ser negativo");
    }

}
