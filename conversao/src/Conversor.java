import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class Conversor {
    private final String apiKey;

    public Conversor(String apiKey) {
        this.apiKey = apiKey;
    }

    public double converter(double amount, Moeda base, Moeda target) {
        try {
            String url = String.format("https://v6.exchangerate-api.com/v6/%s/latest/%s", apiKey, base);
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();

            if (!json.get("result").getAsString().equals("success")) {
                return -1;
            }

            double taxa = json.getAsJsonObject("conversion_rates").get(target.name()).getAsDouble();
            return amount * taxa;

        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }
}
