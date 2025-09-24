package chat;

public class TestChat {
    public static void main(String[] args) {
        // inicia o servidor em uma thread separada
        new Thread(() -> {
            ChatServer servidor = new ChatServer(12345);
            servidor.start();
        }).start();

        // pequena pausa para o servidor iniciar
        try { Thread.sleep(1000); } catch (InterruptedException e) {}

        // cria e testa o cliente
        ChatClient cliente = new ChatClient("localhost", 12345);
        cliente.start("Olá, servidor!");
        cliente.start("Teste de mensagem");
    }
}
