package com.wikimedia.producer;


import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class WikiEventStreamTest {

    public static void main(String[] args) throws Exception {
        testEventStream("https://stream.wikimedia.org/v2/stream/recentchange");
    }

    public static void testEventStream(String url) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "text/event-stream")
                .header("User-Agent", "MyJavaApp/1.0 (https://example.com/; myemail@example.com)") // 👈 REQUIRED
                .build();

        HttpResponse<java.io.InputStream> response =
                client.send(request, HttpResponse.BodyHandlers.ofInputStream());

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(response.body()))) {
            String line;
            int count = 0;
            System.out.println("Listening to events...\n");
            while ((line = reader.readLine()) != null && count < 10) { // Limit to 10 events for demo
                if (!line.isBlank()) {
                    System.out.println(line);
                }
                if (line.startsWith("data:")) {
                    count++;
                }
            }
        }
    }
}
