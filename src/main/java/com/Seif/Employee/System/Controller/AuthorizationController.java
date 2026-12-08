package com.Seif.Employee.System.Controller;

import DTO.TokenResponse;
import com.Seif.Employee.System.Services.ExchangeCodeForTokenService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;

@Controller
public class AuthorizationController {
    private final ExchangeCodeForTokenService exchangeService;

    public AuthorizationController(ExchangeCodeForTokenService exchangeService) {
        this.exchangeService = exchangeService;
    }

    @GetMapping("/callback")
    public String callback(
            @RequestParam String code,
            HttpSession session
    ) throws IOException, InterruptedException {
        TokenResponse tokenResponse = exchangeService.exchange(code);
        session.setAttribute("access_token", tokenResponse.getAccessToken());
        session.setAttribute("refresh_token", tokenResponse.getRefreshToken());
        session.setAttribute("id_token", tokenResponse.getIdToken());
        return "redirect:/?code= " + code;
    }
}