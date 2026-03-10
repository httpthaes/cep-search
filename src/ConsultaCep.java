import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaCep {

    public Endereco buscaEndereco(String cep) {
        URI url = URI.create("https://viacep.com.br/ws/" + cep + "/json/");

        HttpRequest request = HttpRequest.newBuilder()
                .uri((url))
                .build();

        try {
            if (cep.length() != 8) {
                throw new CepInvalidoException("CEP deve conter 8 dígitos.");
            }

            HttpResponse<String> response = HttpClient
                    .newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            String json = response.body();

            Gson gson = new GsonBuilder().create();

            Endereco endereco = gson.fromJson(json, Endereco.class);

            if (endereco.cep() == null) {
                throw new CepNaoEncontradoException("CEP não encontrado.");
            }

            return endereco;

        } catch (CepInvalidoException | CepNaoEncontradoException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Não consegui obter o endereço a partir desse CEP.");
        }
    }
}
