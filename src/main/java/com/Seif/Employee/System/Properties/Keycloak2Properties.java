package com.Seif.Employee.System.Properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@ConfigurationProperties(prefix = "keycloak2")
@Component
@Getter
@Setter
public class Keycloak2Properties {

    private String serverUrl;
    private String realm;
    private String clientId;
    private String clientSecret;
    private String tokenUri;
}
