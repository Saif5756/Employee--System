package com.Seif.Employee.System.Controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TokenController {

    @GetMapping("/token")
    public ResponseEntity<String> token(HttpSession session) {
        String accessToken = (String) session.getAttribute("access_token");
        if (accessToken == null || accessToken.isBlank()) {
            // No login session: do not return a 200 with an empty body.
            // The dashboard treats a non-2xx response as "not logged in".
            return ResponseEntity.status(401).build();
        }
        return ResponseEntity.ok(accessToken);
    }
}
