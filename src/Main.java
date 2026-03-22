import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner scanner = new Scanner(System.in);
        ApiService api = new ApiService();
        ArrayList<Filme> listaFilmes = new ArrayList<>();

        int opcao = 1;

        do {
            System.out.println("Digite o filme que está buscando (em inglês): ");
            var busca = scanner.nextLine();


            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(api.buscaFilme(busca)))
                    .build();
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            String json = response.body();

            Gson gson = new GsonBuilder()
                    .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
                    .create();
            FilmeOmdb filmeOmdb = gson.fromJson(json, FilmeOmdb.class);
            Filme filme = new Filme(filmeOmdb);
            listaFilmes.add(filme);
            System.out.println(filme);

            System.out.println("\nDeseja buscar outro filme? 1 - Sim / 0 - Sair");
            String entrada = scanner.nextLine();

            if (entrada.equals("1")) {
                opcao = 1;
            } else if (entrada.equals("0")) {
                opcao = 0;
            } else {
                System.out.println("Comando inválido! Digite 1 para continuar ou 0 para sair.");
                opcao = 1;
            }

        } while (opcao != 0);

        Collections.sort(listaFilmes);
        // Exibe a lista no final
        System.out.println("\nFilmes buscados:");
        for(Filme f : listaFilmes){

            System.out.println(f.nome() + f.anoLancamento());
        }
    }
}
