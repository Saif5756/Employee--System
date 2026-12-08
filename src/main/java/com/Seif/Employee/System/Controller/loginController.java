package com.Seif.Employee.System.Controller;

import com.Seif.Employee.System.Services.AuthorizationUrlService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.IOException;

@Controller
public class loginController {

    private final AuthorizationUrlService authorizationUrlService;

    public loginController(AuthorizationUrlService authorizationUrlService) {
        this.authorizationUrlService = authorizationUrlService;
    }

    @GetMapping("/login")
    public void login(HttpServletResponse response) throws IOException {
        response.sendRedirect(authorizationUrlService.buildUrl());

    }
}

