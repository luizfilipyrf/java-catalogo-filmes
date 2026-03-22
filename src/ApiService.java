public class ApiService {
    public String buscaFilme(String nomeFilme) {
        String endereco = "https://www.omdbapi.com/?t=" + nomeFilme.replace(" ", "+")
                + "&apikey=APIKEY";
        return endereco;
    }
}
