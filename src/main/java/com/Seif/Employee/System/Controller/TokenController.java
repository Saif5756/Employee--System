package com.Seif.Employee.System.Controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TokenController {

    @GetMapping("/token")
    @ResponseBody
    public String token(HttpSession session) {
        return (String) session.getAttribute("access_token");
    }
}

