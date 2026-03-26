/**
 * Cliente.java
 *
 * <p>Implementación de un cliente TCP en Java que establece una conexión con un servidor
 * mediante sockets, envía un mensaje de texto y recibe la respuesta del servidor.</p>
 *
 * <p>Protocolo de comunicación:</p>
 * <ol>
 *   <li>El cliente abre un {@link java.net.Socket} hacia la dirección y puerto del servidor.</li>
 *   <li>Envía una línea de texto a través del flujo de salida.</li>
 *   <li>Lee la respuesta del servidor a través del flujo de entrada.</li>
 *   <li>El recurso {@code Socket} se cierra automáticamente al salir del bloque {@code try-with-resources}.</li>
 * </ol>
 *
 * <p>Uso:</p>
 * <pre>
 *   javac Cliente.java
 *   java Cliente
 * </pre>
 *
 * @author José Luis Quiroz Fabián
 * @version 1.0
 * @see java.net.Socket
 */
import java.io.*;
import java.net.*;

public class Cliente {

    /** Dirección IP o nombre de host del servidor al que se conectará el cliente. */
    private static final String DIRECCION_SERVIDOR = "localhost";

    /** Puerto TCP en el que escucha el servidor. Debe coincidir con {@code Servidor.PUERTO}. */
    private static final int PUERTO = 12345;

    /**
     * Punto de entrada del programa cliente.
     *
     * <p>Abre una conexión TCP con el servidor, envía el mensaje {@code "Hola, Servidor!"}
     * e imprime en consola la respuesta recibida.</p>
     *
     * @param args Argumentos de línea de comandos (no utilizados en esta versión).
     * @throws IOException Si ocurre un error de E/S al abrir el socket o en la
     *                     transmisión de datos.
     */
    public static void main(String[] args) throws IOException {

        // try-with-resources garantiza el cierre del socket aunque ocurra una excepción
        try (Socket socket = new Socket(DIRECCION_SERVIDOR, PUERTO)) {

            // Canal de salida: envía datos al servidor (autoFlush = true)
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

            // Canal de entrada: recibe datos del servidor
            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            // Mensaje que se enviará al servidor
            String mensaje = "Hola, Servidor!";
            salida.println(mensaje);
            System.out.println("Mensaje enviado al servidor: " + mensaje);

            // Lectura bloqueante: espera hasta recibir una línea completa del servidor
            String respuestaServidor = entrada.readLine();
            System.out.println("Respuesta del servidor: " + respuestaServidor);
        }
        // El socket se cierra automáticamente aquí (try-with-resources)
    }
}
