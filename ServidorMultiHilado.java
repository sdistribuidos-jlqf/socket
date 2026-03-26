/**
 * ServidorMultiHilado.java
 *
 * <p>Implementación de un servidor TCP multihilado en Java. A diferencia del servidor
 * secuencial ({@code Servidor}), este servidor crea un nuevo {@link Thread} para cada
 * cliente que se conecta, permitiendo atender múltiples clientes de forma concurrente.</p>
 *
 * <p>La clase implementa {@link Runnable} de modo que cada instancia puede ejecutarse
 * en su propio hilo. El rol de la instancia se determina por el constructor utilizado:</p>
 * <ul>
 *   <li>{@link #ServidorMultiHilado()} — actúa como servidor principal: crea el
 *       {@code ServerSocket} y lanza hilos para cada cliente.</li>
 *   <li>{@link #ServidorMultiHilado(Socket)} — actúa como manejador de cliente:
 *       se ejecuta dentro de un hilo y procesa la comunicación con un cliente específico.</li>
 * </ul>
 *
 * <p>Protocolo de comunicación por hilo:</p>
 * <ol>
 *   <li>Lee una línea de texto enviada por el cliente.</li>
 *   <li>Imprime el mensaje en consola del servidor.</li>
 *   <li>Responde al cliente con un mensaje de eco.</li>
 *   <li>Cierra el socket del cliente.</li>
 * </ol>
 *
 * <p>Uso:</p>
 * <pre>
 *   javac ServidorMultiHilado.java
 *   java ServidorMultiHilado
 * </pre>
 *
 * @author José Luis Quiroz Fabián
 * @version 1.0
 * @see java.net.ServerSocket
 * @see java.lang.Runnable
 * @see Servidor
 */
import java.io.*;
import java.net.*;

public class ServidorMultiHilado implements Runnable {

    /** Puerto TCP en el que el servidor escucha conexiones entrantes. */
    static final int PUERTO = 12345;

    /**
     * Socket de comunicación con un cliente específico.
     * Solo se inicializa cuando la instancia actúa como manejador de cliente.
     */
    private Socket socket;

    // -------------------------------------------------------------------------
    // Constructores
    // -------------------------------------------------------------------------

    /**
     * Constructor del servidor principal.
     *
     * <p>Al instanciarse, invoca {@link #initServidor()} para arrancar el ciclo
     * de aceptación de conexiones.</p>
     */
    public ServidorMultiHilado() {
        try {
            initServidor();
        } catch (Exception e) {
            System.out.println("Error en el servidor: " + e.getMessage());
        }
    }

    /**
     * Constructor del manejador de cliente.
     *
     * <p>Recibe el socket ya establecido con un cliente para que el método
     * {@link #run()} pueda procesarlo en su propio hilo.</p>
     *
     * @param socket Socket de comunicación con el cliente conectado.
     */
    public ServidorMultiHilado(Socket socket) {
        this.socket = socket;
    }

    // -------------------------------------------------------------------------
    // Métodos del servidor principal
    // -------------------------------------------------------------------------

    /**
     * Inicializa el {@link ServerSocket} y entra en el bucle principal de aceptación
     * de conexiones.
     *
     * <p>Por cada cliente aceptado se crea una nueva instancia de
     * {@code ServidorMultiHilado} como manejador y se le asigna un {@link Thread}
     * independiente. El hilo principal vuelve inmediatamente a {@code accept()}
     * para atender la siguiente conexión.</p>
     *
     * @throws Exception Si ocurre un error al crear el {@code ServerSocket} o al
     *                   aceptar conexiones.
     */
    public void initServidor() throws Exception {

        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {

            System.out.println("Servidor multihilado iniciado en el puerto: " + PUERTO);

            while (true) {
                System.out.println("Esperando una conexión...");

                // accept() bloquea hasta que llega un cliente
                Socket socketCliente = serverSocket.accept();

                // Crea un manejador dedicado para el cliente recién conectado
                ServidorMultiHilado manejador = new ServidorMultiHilado(socketCliente);

                // Lanza el manejador en un hilo independiente
                Thread hiloCliente = new Thread(manejador);
                hiloCliente.start();

                System.out.println("Cliente conectado. Hilo iniciado: " + hiloCliente.getName());
            }
        }
    }

    // -------------------------------------------------------------------------
    // Método de la interfaz Runnable (manejador de cliente)
    // -------------------------------------------------------------------------

    /**
     * Lógica de atención al cliente ejecutada en un hilo independiente.
     *
     * <p>Lee el mensaje enviado por el cliente, lo muestra en consola, envía una
     * respuesta de eco y cierra el socket al finalizar.</p>
     *
     * <p>Este método es invocado automáticamente por el {@link Thread} asignado
     * al manejador.</p>
     */
    @Override
    public void run() {

        try (PrintWriter salida  = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader entrada = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()))) {

            System.out.println("Confirmando conexión al cliente...");

            // Lectura bloqueante: espera la primera línea enviada por el cliente
            String mensajeCliente = entrada.readLine();
            System.out.println("Recibido del cliente: " + mensajeCliente);

            // Eco al cliente con el mensaje recibido
            salida.println("Hola, Cliente! Recibí tu mensaje: " + mensajeCliente);

            System.out.println("Cerrando conexión con el cliente...");

        } catch (IOException e) {
            System.err.println("Error en la comunicación con el cliente: " + e.getMessage());
        }
        // Los recursos (PrintWriter, BufferedReader y Socket) se cierran aquí
    }

    // -------------------------------------------------------------------------
    // Punto de entrada
    // -------------------------------------------------------------------------

    /**
     * Punto de entrada del programa.
     *
     * <p>Crea una instancia del servidor principal, lo que dispara internamente
     * el ciclo de aceptación de conexiones.</p>
     *
     * @param args Argumentos de línea de comandos (no utilizados en esta versión).
     * @throws IOException No se lanza directamente aquí; las excepciones se manejan
     *                     dentro del constructor.
     */
    public static void main(String[] args) throws IOException {
        new ServidorMultiHilado();
    }
}
