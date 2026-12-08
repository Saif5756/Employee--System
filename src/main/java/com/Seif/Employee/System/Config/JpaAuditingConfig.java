package com.Seif.Employee.System.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

import java.util.Optional;

@Configuration
public class JpaAuditingConfig {

    @Bean
    public AuditorAware<String> auditorProvider() {

        return () -> {

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

            if (authentication == null || !authentication.isAuthenticated()) {


                return Optional.empty();
            }

            if (authentication instanceof JwtAuthenticationToken jwtAuthenticationToken) {

                Jwt jwt = jwtAuthenticationToken.getToken();

                String username = jwt.getClaimAsString("preferred_username");

                return Optional.ofNullable(username);
            }

            return Optional.of(authentication.getName());
        };
    }
}