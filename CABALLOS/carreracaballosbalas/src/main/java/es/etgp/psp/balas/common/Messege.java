package es.etgp.psp.balas.common;

// Leer README.md para entender el formato de los mensajes entre cliente y servidor.
public class Messege {

    // MENSAJES CLIENTE
    
    public static final String MSG_CLIENTE_GANA = "WIN";
    public static final String MSG_CLIENTE_PIERDE = "LOSE";
    public static final String MSG_CLIENTE_AVANZA = "%d";
    
    
    // MENSAJES SERVIDOR
    
    public static final String MSG_SERVIDOR_PREGUNTA_VICTORIA = "U_WIN?";
    public static final String MSG_SERVIDOR_COMANDO_AVANCE = "%d";
    public static final String MSG_SERVIDOR_REGISTRO = "null";
    public static final String MSG_UNIDO = "Jugador %s se ha unido a la carrera.";
    public static final String MSG_AVANCE = "Jugador %d avanza %d casillas.";
    public static final String MSG_TODOS_JUGADORES_CONECTADOS = "\nTodos los jugadores conectados. Iniciando carrera...\n";
    public static final String MSG_JUGADOR_CONECTADO = "Jugador %s conectado.";  
    
    
    // MENSAJES DE ESTADO
    
    public static final String MSG_CARRERA_INICIADA = "La carrera ha comenzado!";
    public static final String MSG_TURNO_JUGADOR = "Es tu turno para avanzar.";
    public static final String MSG_BIENVENIDA = "Bienvenido a la carrera de caballos de Balas!";
    public static final String MSG_ESPERANDO_JUGADORES = "Esperando a que se unan más jugadores...";
    public static final String MSG_FIN_CARRERA = "Carrera finalizada. Cerrando...";
    
    
    // MENSAJES DE RESULTADO
    
    public static final String MSG_GANADOR = "¡Felicidades %s! Has ganado la carrera!";
    public static final String MSG_PERDER = "Has perdido la carrera.";
    public static final String MSG_AVANCE_REALIZADO = "Has avanzado %d casillas. Total de casillas: %d.";
    
    
    // MENSAJES DE INFORMACIÓN
    
    public static final String MSG_PUERTO = "El puerto del servidor es: %s";
    public static final String MSG_JUGADOR_REGISTRADO = "Jugador %s registrado con ID %d.";
    public static final String MSG_ESPERANDO_RESPUESTA = "Esperando respuesta del cliente...";
    
    // MENSAJES DE ERROR
    
    public static final String ERROR_CONEXION = "Error de conexión con el servidor: %s";
    public static final String ERROR_MENSAJE_INVALIDO = "Mensaje inválido recibido.";
    public static final String ERROR_JUGADOR_NO_ENCONTRADO = "Jugador con ID %d no encontrado.";
    public static final String ERROR_CARRERA_NO_INICIADA = "La carrera aún no ha comenzado.";
    public static final String ERROR_INDICE_INVALIDO = "ERROR: Índice inválido %d para array de tamaño %d";
    public static final String ERROR_NO_RESPUESTA_CLIENTE = "Error: No se recibió respuesta del cliente %s";
    public static final String ERROR_HILO_INTERRUMPIDO = "Hilo interrumpido";
    public static final String ERROR_NOMBRE_CLIENTE = "Nombre enviado: %s";

}

