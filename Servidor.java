/**
 * Servidor.java
 *
 * <p>Implementación de un servidor TCP simple (monohilado) en Java. El servidor escucha
 * conexiones entrantes en un puerto fijo, procesa cada cliente de forma secuencial —es decir,
 * atiende a un cliente a la vez— y devuelve un mensaje de confirmación.</p>
 *
 * <p>Protocolo de comunicación:</p>
 * <ol>
 *   <li>El servidor crea un {@link java.net.ServerSocket} y queda bloqueado en
 *       {@code accept()} esperando clientes.</li>
 *   <li>Al llegar una conexión, lee una línea de texto del cliente.</li>
 *   <li>Responde al cliente con un mensaje de eco prefijado con {@code "Hola, Cliente! Recibí tu mensaje: "}.</li>
 *   <li>Cierra el socket del cliente y vuelve a esperar nuevas conexiones.</li>
 * </ol>
 *
 * <p><b>Limitación:</b> al ser monohilado, un cliente debe terminar antes de que el
 * siguiente sea atendido. Para un servidor concurrente véase {@code ServidorMultiHilado}.</p>
 *
 * <p>Uso:</p>
 * <pre>
 *   javac Servidor.java
 *   java Servidor
 * </pre>
 *
 * @author José Luis Quiroz Fabián
 * @version 1.0
 * @see java.net.ServerSocket
 * @see ServidorMultiHilado
 */
import java.io.*;
import java.net.*;

public class Servidor {

    /**
     * Punto de entrada del programa servidor.
     *
     * <p>Crea un {@link ServerSocket} en {@code PUERTO} y entra en un bucle infinito
     * que acepta y atiende conexiones de clientes de forma secuencial.</p>
     *
     * @param args Argumentos de línea de comandos (no utilizados en esta versión).
     * @throws IOException Si ocurre un error al crear el {@code ServerSocket} o al
     *                     manipular los flujos de datos del cliente.
     */
    public static void main(String[] args) throws IOException {

        /** Puerto TCP en el que el servidor escuchará conexiones entrantes. */
        final int PUERTO = 12345;

        // try-with-resources cierra automáticamente el ServerSocket al finalizar
        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {

            System.out.println("Servidor iniciado y escuchando en el puerto: " + PUERTO);

            // Bucle principal: atiende clientes de manera continua e indefinida
            while (true) {

                // accept() es bloqueante: el hilo queda suspendido hasta recibir una conexión
                Socket clienteSocket = serverSocket.accept();
                System.out.println("Cliente conectado: " + clienteSocket.getRemoteSocketAddress());

                // Canal de entrada: recibe datos del cliente
                BufferedReader entrada = new BufferedReader(
                        new InputStreamReader(clienteSocket.getInputStream()));

                // Canal de salida: envía datos al cliente (autoFlush = true)
                PrintWriter salida = new PrintWriter(clienteSocket.getOutputStream(), true);

                // Lectura del mensaje enviado por el cliente
                String mensajeCliente = entrada.readLine();
                System.out.println("Recibido del cliente: " + mensajeCliente);

                // Respuesta al cliente con eco del mensaje recibido
                salida.println("Hola, Cliente! Recibí tu mensaje: " + mensajeCliente);

                // Cierre del socket de cliente; libera el canal de comunicación
                clienteSocket.close();
            }
        }
        // El ServerSocket se cierra automáticamente aquí (try-with-resources)
    }
}
