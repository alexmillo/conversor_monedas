package com.millo.conversor;

import java.net.http.*;
import java.net.URI;

public class ApiService {
    private static final String API_URL = "https://api.exchangerate.host/latest?base=USD";

    public static String getRates() throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }
}
