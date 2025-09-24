package chat;

import java.io.*;
import java.net.*;

public class ChatClient {
    private String host;
    private int porta;

    public ChatClient(String host, int porta) {
        this.host = host;
        this.porta = porta;
    }

    public void start(String mensagem) {
        try (
            Socket socket = new Socket(host, porta);
            PrintWriter saida = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        ) {
            // envia mensagem para o servidor
            saida.println(mensagem);

            // recebe resposta
            String resposta = entrada.readLine();
            System.out.println("Resposta do servidor: " + resposta);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
