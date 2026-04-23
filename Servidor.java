import java.io.*;
import java.net.*;

public class Servidor {
    public static void main(String[] args) throws IOException { // Se ocorrer algum erro de I/O será lançado uma exceção
        ServerSocket servidor = new ServerSocket(12345); // A porta do servidor é criada
        System.out.println("Aguardando Conexão..."); // Essa mensagem só será exibida quando o cliente fazer a conexão

        Socket socket = servidor.accept(); // Aguardando conexão do cliente
        System.out.println("Cliente foi conectado com sucesso!"); // Essa mensagem so será exibida quando o cliente estabelecer um socket com o servidor

        BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream())); // Permite que o servidor possa ler os dados enviados pelo cliente
        PrintWriter saida = new PrintWriter(socket.getOutputStream(), true); // Permite que o Servidor possa enviar dados para o cliente

        String message = entrada.readLine(); // Lê a mensagem que o cliente mandou para o servidor
        System.out.println("Cliente mandou: " + message); // Mensagem do cliente é exibida
        saida.println("Mensagem recebida pelo Servidor!"); // Essa mensagem é enviada para o cliente quando a classe Cliente for executada

        //Fechando os Sockets, é sempre necessário fazer isso
        socket.close();
        servidor.close();
        entrada.close();
        saida.close();


    }

}
