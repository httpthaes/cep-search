import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ConsultaCep consultaCep = new ConsultaCep();
        Scanner scanner = new Scanner(System.in);

        String cep = "";
        while (!cep.equalsIgnoreCase("sair")) {
            System.out.println("Digite um número de CEP para consulta ou 'sair' para fechar.");
            cep = scanner.nextLine();

            if (cep.equalsIgnoreCase("sair")) {
                break;
            }

            try {
                Endereco endereco = consultaCep.buscaEndereco(cep);
                System.out.println(endereco);

                GeradorDeArquivo novoArquivo = new GeradorDeArquivo();
                novoArquivo.salvaJson(endereco);
            } catch (CepInvalidoException | CepNaoEncontradoException | IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}