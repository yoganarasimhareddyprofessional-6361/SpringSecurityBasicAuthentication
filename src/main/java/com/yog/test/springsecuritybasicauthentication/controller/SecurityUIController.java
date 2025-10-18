package com.yog.test.springsecuritybasicauthentication.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityUIController {

    @GetMapping("/home")
    //Dont want to Authenticate
    public String welcomePage() {
        return "Welcome to page Security UI";
    }

    @GetMapping("/login")
    //Dont want to Authenticate
    public String loginPage() {
        return "Login Page";
    }

    @GetMapping("/secured")
    //want to Authenticate
    public String securedPage() {
        return "Secured Page";
    }

}
