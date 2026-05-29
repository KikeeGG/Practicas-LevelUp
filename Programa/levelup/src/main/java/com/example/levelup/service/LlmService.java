package com.example.levelup.service;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.FileInputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Properties;

public class LlmService {

    private static final String OPENROUTER_URL = "https://openrouter.ai/api/v1/chat/completions";
    private static final String CONFIG_PATH = "C:/levelupConfig/config.properties";

    public String sugerirNombreProducto(String tipo, String franquicia) {
        String prompt = "Sugiere un único nombre llamativo y original para un producto otaku del tipo '"
                + tipo + "' basado en la franquicia '" + franquicia + "'. "
                + "Devuelve solo el nombre, sin explicación.";

        try {
            String apiKey = cargarApiKey();

            HttpClient client = HttpClient.newHttpClient();

            JsonObject message = new JsonObject();
            message.addProperty("role", "user");
            message.addProperty("content", prompt);

            JsonArray messages = new JsonArray();
            messages.add(message);

            JsonObject body = new JsonObject();
            body.addProperty("model", "openrouter/free");
            body.add("messages", messages);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI(OPENROUTER_URL))
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .header("HTTP-Referer", "http://localhost")
                    .header("X-Title", "LevelUp")
                    .POST(HttpRequest.BodyPublishers.ofString(body.toString()))
                    .build();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();

            return json.getAsJsonArray("choices")
                    .get(0)
                    .getAsJsonObject()
                    .getAsJsonObject("message")
                    .get("content")
                    .getAsString()
                    .trim();

        } catch (Exception e) {
            e.printStackTrace();
            return "ERROR IA";
        }
    }

    private String cargarApiKey() throws Exception {
        Properties props = new Properties();
        // CONFIG_PATH está en mi PC, C:/levelupConfig/config.properties
        try (FileInputStream input = new FileInputStream(CONFIG_PATH)) {
            props.load(input);
            return props.getProperty("OPENROUTER_API_KEY");
        }
    }
}