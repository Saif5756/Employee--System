package com.Seif.Employee.System.Properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "keycloak")
@Getter
@Setter
public class KeycloakProperties {

    private String realm;
    private String serverUrl;

    private String clientId;
    private String clientSecret;

    private String redirectUri;

}
