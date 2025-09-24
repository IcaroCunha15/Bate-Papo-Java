package chat;

import java.io.*;
import java.net.*;
import java.util.concurrent.*;

public class ChatServer {
    private int porta;
    private ExecutorService pool = Executors.newCachedThreadPool();

    public ChatServer(int porta) {
        this.porta = porta;
    }

    public void start() {
        try (ServerSocket servidor = new ServerSocket(porta)) {
            System.out.println("Servidor iniciado na porta " + porta);

            while (true) {
                Socket cliente = servidor.accept();
                pool.execute(new ClientHandler(cliente));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // classe interna que trata os clientes
    private static class ClientHandler implements Runnable {
        private Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try (
                BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter saida = new PrintWriter(socket.getOutputStream(), true);
            ) {
                String msg;
                while ((msg = entrada.readLine()) != null) {
                    System.out.println("Cliente disse: " + msg);
                    saida.println("Servidor ecoa: " + msg);
                }
            } catch (IOException e) {
                System.out.println("Conexão encerrada: " + e.getMessage());
            }
        }
    }
}
