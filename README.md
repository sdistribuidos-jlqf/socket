# Comunicación mediante Sockets TCP en Java

Práctica de programación distribuida que ilustra el uso de **sockets TCP** en Java para la comunicación entre procesos. Incluye un servidor simple (monohilado), un servidor multihilado y un cliente de prueba.

---

## Contenido del repositorio

```
├── Cliente.java               # Cliente TCP
├── Servidor.java              # Servidor TCP monohilado
├── ServidorMultiHilado.java   # Servidor TCP multihilado (Runnable)
└── mensajes.tex               # Reporte en LaTeX
```

---

## Descripción

### `Cliente.java`
Abre una conexión TCP con el servidor, envía el mensaje `"Hola, Servidor!"` y muestra en consola la respuesta recibida. El socket se cierra automáticamente mediante *try-with-resources*.

### `Servidor.java`
Servidor **secuencial**: escucha en el puerto `12345`, acepta una conexión a la vez, lee el mensaje del cliente, responde con un eco y cierra el socket antes de aceptar la siguiente conexión.

### `ServidorMultiHilado.java`
Servidor **concurrente**: por cada cliente aceptado crea un nuevo `Thread` que ejecuta la comunicación de forma independiente, permitiendo atender múltiples clientes simultáneamente.

---

## Requisitos

| Herramienta | Versión mínima |
|-------------|---------------|
| Java JDK    | 8             |
| javac / java | incluidos en JDK |

> Para compilar el reporte se requiere una distribución de **LaTeX** (p. ej. TeX Live o MiKTeX).

---

## Compilación y ejecución

### 1. Compilar

```bash
javac Servidor.java
javac ServidorMultiHilado.java
javac Cliente.java
```

### 2. Ejecutar el servidor (elige uno)

```bash
# Servidor monohilado
java Servidor

# Servidor multihilado
java ServidorMultiHilado
```

### 3. Ejecutar el cliente (en otra terminal)

```bash
java Cliente
```

**Salida esperada en el cliente:**
```
Mensaje enviado al servidor: Hola, Servidor!
Respuesta del servidor: Hola, Cliente! Recibí tu mensaje: Hola, Servidor!
```

---

## Protocolo de comunicación

```
Cliente                        Servidor
  |                               |
  |----  connect(localhost:12345) -->|
  |                               |
  |----  "Hola, Servidor!\n"  --->|
  |                               |
  |<--- "Hola, Cliente! ..."  ----|
  |                               |
  |----  close()              --->|
```

---

## Reporte LaTeX

El archivo `mensajes.tex` contiene la documentación completa de la práctica. Para compilarlo:

```bash
pdflatex mensajes.tex
pdflatex mensajes.tex   # segunda pasada para tabla de contenidos
```

---

## Autor

**José Luis Quiroz Fabián**

---

## Licencia

Este proyecto se distribuye con fines académicos.
