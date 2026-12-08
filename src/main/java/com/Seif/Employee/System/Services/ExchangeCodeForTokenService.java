package com.Seif.Employee.System.Services;


import DTO.TokenResponse;
import com.Seif.Employee.System.Properties.KeycloakProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

@Service
public class ExchangeCodeForTokenService {

    private final KeycloakProperties properties;
    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public ExchangeCodeForTokenService(KeycloakProperties properties) {
        this.properties = properties;
    }

    public TokenResponse exchange(String code) throws IOException, InterruptedException {

        String body =
                "grant_type=authorization_code"
                        + "&client_id=" + URLEncoder.encode(properties.getClientId(), StandardCharsets.UTF_8)
                        + "&client_secret=" + URLEncoder.encode(properties.getClientSecret(), StandardCharsets.UTF_8)
                        + "&code=" + URLEncoder.encode(code, StandardCharsets.UTF_8)
                        + "&redirect_uri=" + URLEncoder.encode(properties.getRedirectUri(), StandardCharsets.UTF_8);

        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(properties.getServerUrl()
                + "/realms/" + properties.getRealm()
                + "/protocol/openid-connect/token"))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new RuntimeException("Token exchange failed: " + response.statusCode() + "\n" + response.body());
        }
        return mapper.readValue(response.body(), TokenResponse.class);
    }

}
