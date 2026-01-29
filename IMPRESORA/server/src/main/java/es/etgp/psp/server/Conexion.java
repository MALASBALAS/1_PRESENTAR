package es.etgp.psp.server;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

public class Conexion {

    public static String leer(Socket cliente) throws IOException {
        BufferedReader aux = new BufferedReader(new InputStreamReader(cliente.getInputStream()));

        String msg = aux.readLine();

        return msg;
    }

    public static void enviar(Socket cliente, String msg) throws IOException {
        BufferedWriter aux = new BufferedWriter(new OutputStreamWriter(cliente.getOutputStream()));

        aux.write(msg);
        aux.flush();
    }
}
