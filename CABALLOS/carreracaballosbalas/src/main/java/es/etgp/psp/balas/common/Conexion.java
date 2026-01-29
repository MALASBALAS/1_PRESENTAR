package es.etgp.psp.balas.common;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Conexion {

    public static void enviar(Socket socket, String mensaje) {
        try {
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            out.println(mensaje);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String recibir(Socket socket) {
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            return in.readLine();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
