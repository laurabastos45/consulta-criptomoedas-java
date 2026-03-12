package br.com.ProjetoAPI.service;

import br.com.ProjetoAPI.model.CriptoMoeda;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaCriptoService {
    private final HttpClient client = HttpClient.newHttpClient();

    public CriptoMoeda buscarMoeda(String moeda) throws IOException, InterruptedException {

        String base = "https://api.coingecko.com/api/v3/simple/price";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(base + "?ids=" + moeda + "&vs_currencies=brl"))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        String body = response.body();

        JsonObject json = JsonParser.parseString(body).getAsJsonObject();

        if (json.has(moeda)) {
            JsonObject resposta = json.getAsJsonObject(moeda);
            double valor = resposta.get("brl").getAsDouble();
            return new CriptoMoeda(moeda, valor);
        }

        return null;
    }
}


