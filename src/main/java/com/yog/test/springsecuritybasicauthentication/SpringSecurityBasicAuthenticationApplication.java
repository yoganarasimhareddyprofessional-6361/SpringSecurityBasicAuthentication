package com.yog.test.springsecuritybasicauthentication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication
//@SpringBootApplication(exclude = {org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class})
// when u dont want a default security configuration form page on UI u can exclude it by above line or in application.properties
public class SpringSecurityBasicAuthenticationApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringSecurityBasicAuthenticationApplication.class, args);
    }

}
