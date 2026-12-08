package com.Seif.Employee.System.Clients;

import DTO.TokenResponse;
import com.Seif.Employee.System.Config.KeyclokafeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "keycloakClient",
        url = "http://localhost:9090",
        configuration = KeyclokafeignConfig.class
)
public interface KeycloakClient {

    @PostMapping(
            value = "/realms/${keycloak2.realm}/protocol/openid-connect/token",
            consumes = "application/x-www-form-urlencoded"
    )
    TokenResponse getToken(@RequestBody MultiValueMap<String, String> form);
}
