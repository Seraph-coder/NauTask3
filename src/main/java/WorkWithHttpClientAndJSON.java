import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * <p>Класс для работы с HttpClient и JSON.</p>
 *
 * <p>Принцип работы:
 * <ol>
 * <li>Создаем HttpClient</li>
 * <li>Создаем HttpRequest с указанием URI</li>
 * <li>Отправляем запрос и получаем HttpResponse</li>
 * <li>Извлекаем тело ответа в виде строки</li>
 * <li>Используем ObjectMapper для парсинга JSON-строки в JsonNode</li>
 * <li>Извлекаем нужные данные из JsonNode и выводим их на консоль</li>
 * </ol>
 * </p>
 *
 */
public class WorkWithHttpClientAndJSON {
    public static void main(String[] args) {
        try (HttpClient client = HttpClient.newHttpClient()) {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://httpbin.org/anything"))
                    .header("Accept", "application/json, text/html, application/xml")
                    .build();

            HttpResponse<String> response;
            try {
                response = client.send(request,
                        HttpResponse.BodyHandlers.ofString());
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException(e);
            }

            String body = response.body();

            ObjectMapper mapper = new ObjectMapper();
            JsonNode rootNode = mapper.readTree(body);

            String acceptHeader = rootNode.get("headers").get("Accept").asText();
            System.out.println("Допустимые типы ответа (Accept): " + acceptHeader);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}