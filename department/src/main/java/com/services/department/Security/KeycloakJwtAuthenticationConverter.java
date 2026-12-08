package com.services.department.Security;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static java.util.stream.Collectors.toList;

public class KeycloakJwtAuthenticationConverter
        implements Converter<Jwt, AbstractAuthenticationToken> {

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {

        Map<String, Object> realmAccess =
                jwt.getClaim("realm_access");

        List<String> roles = List.of();

        if (realmAccess != null) {
            Object rolesObject = realmAccess.get("roles");

            if (rolesObject instanceof Collection<?> collection) {
                roles = collection.stream()
                        .map(Object::toString)
                        .toList();
            }
        }

        List<String> authorities = roles.stream()
                .map(role -> "ROLE_" + role)
                .toList();

        return new JwtAuthenticationToken(
                jwt,
                authorities
                        .stream()
                        .map(org.springframework.security.core.authority.SimpleGrantedAuthority::new)
                        .collect(toList())
        );
    }
}