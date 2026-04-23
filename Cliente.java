import java.io.*;
import java.net.*;
import java.nio.Buffer;

public class Cliente {
    public static void main(String[] args) throws IOException {
    Socket socket = new Socket("localhost", 12345); // Aqui criamos um socket com o servidor, evidenciando a porta de "escuta" e o local do servidor (Nesse caso, na mesma máquina)
        System.out.println("Cliente Conectado ao Servidor!"); // Essa mensagem será exibida quando as duas classes (Cliente e Servidor) estiverem sendo executadas

        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in)); // serve para ler oq o usuario digitou no teclado
        PrintWriter saida = new PrintWriter(socket.getOutputStream(), true); // Serve para criar um canal onde o Cliente possa enviar os dados para o servidor
        BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream())); // Possibilita que o usuario possa ler os dados enviados pelo Servidor

        System.out.println("Digite algo: ");
        String message = teclado.readLine(); // É realizado a leitura do que o usuario digitou na linha acima
        saida.println(message); //Mensagem é enviada através do canal criado (Objeto "saida" da classe PrintWriter)

        String MsgServidor = entrada.readLine(); // Faz uma leitura da Msg do Servidor
        System.out.println("Mensagem do Servidor: \n"+MsgServidor); // Mensagem do Servidor é exibida

        teclado.close();
        saida.close();
        entrada.close();
        socket.close();

    }
}
