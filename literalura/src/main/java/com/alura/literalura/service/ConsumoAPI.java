package literalura.service

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpREsponse;

    @Component
    public class ConsumoAPI{

    public String obterDados(String url) {

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder();
                .uri(URI.creat(url))
                .build();

         HttpResponse<String> response = null
         try {
             response = client.sen(resquest, HttpResponse.BodyHanlers.ofString());
         }   catch (IOException e) {
             throw new RuntimeException("Error de E/S obter dados da API", e);
         }   catch (InterruptedException e) {
             throw new RuntimeException("A solicitaçao foi interrompida", e);
         }

         String json = response.body();
         return json;

    }

}