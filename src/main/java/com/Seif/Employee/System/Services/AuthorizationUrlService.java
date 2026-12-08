package com.Seif.Employee.System.Services;

import com.Seif.Employee.System.Properties.KeycloakProperties;
import org.springframework.stereotype.Service;

@Service
public class AuthorizationUrlService {

    private final KeycloakProperties properties;

    public AuthorizationUrlService(KeycloakProperties properties) {
        this.properties = properties;
    }

    public String buildUrl() {

        return properties.getServerUrl()

                + "/realms/" + properties.getRealm()

                + "/protocol/openid-connect/auth"

                + "?client_id=" + properties.getClientId()

                + "&response_type=code"

                + "&scope=openid"

                + "&redirect_uri=" + properties.getRedirectUri();
    }
}