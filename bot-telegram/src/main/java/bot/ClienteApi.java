package bot;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;

public class ClienteApi {

    public static final String URL_BASE = "https://diligent-balance-production-dd3f0e0b.up.railway.app";
    private final HttpClient cliente = HttpClient.newHttpClient();

    public String get(String ruta) throws IOException, InterruptedException {
        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE + ruta))
                .GET()
                .build();

        HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());
        if (respuesta.statusCode() == 404) return null;
        if (respuesta.statusCode() != 200) {
            throw new IOException("La API respondió con estado " + respuesta.statusCode());
        }
        return respuesta.body();
    }

    private String leerArchivo(String nombre) throws IOException {
        Path ruta = Path.of(nombre);
        if (!Files.exists(ruta)) {
            Path alterna = Path.of("bot-telegram", nombre);
            if (Files.exists(alterna)) ruta = alterna;
        }
        return Files.readString(ruta, StandardCharsets.UTF_8).trim();
    }

    public int post(String ruta, String json) throws IOException, InterruptedException {
        String credenciales = leerArchivo("credenciales.txt");
        String basic = Base64.getEncoder().encodeToString(credenciales.getBytes(StandardCharsets.UTF_8));

        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE + ruta))
                .header("Content-Type", "application/json")
                .header("Authorization", "Basic " + basic)
                .POST(HttpRequest.BodyPublishers.ofString(json, StandardCharsets.UTF_8))
                .build();

        HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());
        return respuesta.statusCode();
    }
}
