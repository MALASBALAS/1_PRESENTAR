package es.etgp.psp.balas.utils;
import java.net.Socket;
import es.etgp.psp.balas.common.Conexion;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Jugador {
    private Socket socket;
    private String nombre;
    private int puntos;

    public void sumarPuntos(int punto) {
        this.puntos += punto;
        Conexion.enviar(this.socket, String.valueOf(punto));
    }
}
