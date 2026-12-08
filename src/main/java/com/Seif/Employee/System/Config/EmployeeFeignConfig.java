package com.Seif.Employee.System.Config;

import com.Seif.Employee.System.Services.KeycloakTokenServices;
import feign.RequestInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmployeeFeignConfig {

    @Bean
    public RequestInterceptor feignAuthorizationInterceptor(
             KeycloakTokenServices tokenService) {

        return template -> {

            String accessToken =
                    tokenService.getAccessToken();

            template.header(
                    "Authorization",
                    "Bearer " + accessToken
            );
        };
    }
}