package es.etgp.psp.cliente;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Conexion {

    public void enviar(int puerto, String mensaje) throws Exception{
        //Obtener la dirección del equipo
        try (DatagramSocket sSocket = new DatagramSocket()) {
            InetAddress equipo = InetAddress.getByName("localhost");
            
            byte[] mensajeBytes = mensaje.getBytes();
            DatagramPacket msg = new DatagramPacket(mensajeBytes,mensajeBytes.length, equipo, puerto);
            
            sSocket.send(msg);
        }
    }

    public static String recibir(int puerto) throws Exception{
        try (DatagramSocket sSocket = new DatagramSocket(puerto)) {
            byte [] cadena = new byte[20] ;
            
            DatagramPacket msg = new DatagramPacket(cadena, cadena.length);
            
            sSocket.receive(msg);
            
            String datos=new String(msg.getData(),0,msg.getLength());

            return datos;
        }
    }

}
