import java.io.BufferedReader
import java.io.BufferedWriter
import java.net.ServerSocket
import java.net.Socket
import java.nio.charset.Charset
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

private lateinit var serverSocket: ServerSocket
private lateinit var clientSocket: Socket

fun main() {
    try {
        val port = 12345

        serverSocket = ServerSocket(port)

        while (true) {
            println("Server started, listening on $port")

            clientSocket = serverSocket.accept() // linha bloqueante
            println("Client connected,ip $clientSocket.remoteAddress")

            val input = clientSocket.inputStream.bufferedReader(Charset.forName("utf-8"))
            val output = clientSocket.outputStream.bufferedWriter(Charset.forName("utf-8"))

            println("I/O stream Ready")

            Thread {
                tratarClient(input, output)
            }.start()
        }
    } catch (e: Exception) {
        println(e.message)
    } finally {
        clientSocket.close()
        serverSocket.close()
    }
}

fun tratarClient(input: BufferedReader, output: BufferedWriter) {
    while (true) {
        val protocol = input.readLine() // linha bloqueante

        if (protocol !== null) {
            println("Protocol: $protocol")

            val result = processarPedido(protocol)
            output.write(result + "\n")
            output.flush() // força envio
        }

    }
}

fun processarPedido(protocolo: String): String {
    val dataTime = LocalDateTime.now()
    var result = ""
    when (protocolo) {
        "hora" -> {
            val formatter = DateTimeFormatter.ofPattern("HH:mm:ss")
            result = formatter.format(dataTime)
        }

        "data" -> {
            val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
            result = formatter.format(dataTime)
        }
    }

    return result
}