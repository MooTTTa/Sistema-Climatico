package org.sistemaClimatico.infrastructure.api;

import org.json.JSONObject;
import org.sistemaClimatico.domain.entities.Clima;


import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class WeatherApiClient {

    @Value("${weather.api.key}")
    private String apiKey;

    private final HttpClient httpClient = HttpClient.newHttpClient();

    public Clima buscarClimaPorCidade(String cidade) {
        try {
            String cidadeFormatada = URLEncoder.encode(cidade, StandardCharsets.UTF_8);
            String url = "https://api.weatherapi.com/v1/current.json?key=" + apiKey + "&q=" + cidadeFormatada;

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            JSONObject json = new JSONObject(response.body());

            if (json.has("error")) {
                throw new RuntimeException(json.getJSONObject("error").getString("message"));
            }

            JSONObject location = json.getJSONObject("location");
            JSONObject current = json.getJSONObject("current");

            return new Clima(
                    location.getString("name"),
                    location.getString("country"),
                    location.getString("localtime"),
                    (float) current.getDouble("temp_c"),
                    (float) current.getDouble("feelslike_c"),
                    current.getJSONObject("condition").getString("text"),
                    current.getInt("humidity"),
                    (float) current.getDouble("wind_kph"),
                    (float) current.getDouble("pressure_mb")
            );

        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar dados climáticos: " + e.getMessage(), e);
        }
    }
}
