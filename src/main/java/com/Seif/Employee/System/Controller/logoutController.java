package com.Seif.Employee.System.Controller;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@RestController
public class logoutController {

    @Value("${keycloak.server-url}")
    private String serverUrl;

    @Value("${keycloak.realm}")
    private String realm;


    @GetMapping("/keycloak/logout")
    public void logout(HttpSession session,
                       HttpServletResponse response) throws IOException {

        String idToken = (String) session.getAttribute("id_token");
        session.invalidate();
        String logoutUrl = serverUrl + "/realms/" + realm + "/protocol/openid-connect/logout";

        if (idToken != null) {
            logoutUrl += "?id_token_hint=" + URLEncoder.encode(idToken, StandardCharsets.UTF_8);
        }

        logoutUrl += (logoutUrl.contains("?") ? "&" : "?") + "post_logout_redirect_uri=" + URLEncoder.encode("http://localhost:8080/", StandardCharsets.UTF_8);
        response.sendRedirect(logoutUrl);
    }
}
