package com.Seif.Employee.System.Services;

import DTO.TokenResponse;
import com.Seif.Employee.System.Clients.KeycloakClient;
import com.Seif.Employee.System.Properties.Keycloak2Properties;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

@Service
@AllArgsConstructor
public class KeycloakTokenServices {
    private final KeycloakClient keycloakClient;
    private final Keycloak2Properties keycloak2Properties;

    public String getAccessToken() {

        MultiValueMap<String, String> form =
                new LinkedMultiValueMap<>();

        form.add("grant_type", "client_credentials");
        form.add("client_id", keycloak2Properties.getClientId());
        form.add("client_secret", keycloak2Properties.getClientSecret());

        TokenResponse response =
                keycloakClient.getToken(form);

        return response.getAccessToken();
    }
}
