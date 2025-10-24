import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.net.*;
import java.io.*;


public class Main {
    public static void main(String[] args) {


        while (true) {


            try {

                int puerto = 5000;
                DatagramSocket socketUDP = new DatagramSocket(puerto);
                System.out.println("Iniciando servidor");
                byte[] buffer = new byte[1000];
                List<Cliente> clientes = new ArrayList<Cliente>();





                while (true) {


                    System.out.println("Esperando mensaje");


                    DatagramPacket mensajeRecibido = new DatagramPacket(buffer, buffer.length);
                    socketUDP.receive(mensajeRecibido);
                    System.out.println("Datagrama recibido del host: " + mensajeRecibido.getAddress());
                    System.out.println("Desde el puerto : " + mensajeRecibido.getPort());
                    System.out.println("Mensaje: " + new String(mensajeRecibido.getData(), 0, mensajeRecibido.getLength()));

                    Cliente clienteActual = new Cliente();

                    if(mensajeRecibido.getAddress() != clienteActual.getDireccion()) {

                        clienteActual.setDireccion(mensajeRecibido.getAddress());
                        clienteActual.setPuerto(mensajeRecibido.getPort());
                        clienteActual.setNombre(mensajeRecibido.getAddress().getHostName());
                        clientes.add(clienteActual);

                        System.out.println("Se agrego un nuevo cliente a la lista");

                        System.out.println(clienteActual.getDireccion());


                    }



                    //Echo

                    System.out.println("Enviando mensaje Echo");

                    InetAddress direccionHost = mensajeRecibido.getAddress();


                    String mensaje = new String(mensajeRecibido.getData(), 0, mensajeRecibido.getLength());
                    DatagramPacket mensajeEnviar = new DatagramPacket(mensaje.getBytes(), mensaje.length(), direccionHost, puerto);
                    socketUDP.send(mensajeEnviar);

                    System.out.println("Mensaje enviado");

                }

            } catch (SocketException e) {
                System.out.println("Socket: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("IOException: " + e.getMessage());
            }


        }
    }
}