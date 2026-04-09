import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ProcuraCep {

    public Endereco buscaCep (String cep) {
        var endereco = "https://viacep.com.br/ws/" + cep + "/json/";



        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endereco))
                .build();


        try {
            HttpResponse<String> response = HttpClient
                    .newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());


            return new Gson().fromJson(response.body(), Endereco.class);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Cep não localizado");
        }



    }
}
