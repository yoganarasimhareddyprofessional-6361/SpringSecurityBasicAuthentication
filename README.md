SPRING SECURITY


- Authentication
    - who are you?
    - 401 HTTP Response Code
- Authorization
    - what all i can do ?
    - 403 HTTP Response code

# 1) Basic Auth (Authentication)

- Create Springboot project—>
- Dependencies —> spring web , spring security

- Step 1: Controller

```java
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

```

- Step 2: define config class :  read in-line comments

```java
package com.yog.test.springsecuritybasicauthentication.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableWebSecurity
public class EMSSecurityConfig extends WebSecurityConfigurerAdapter {

    //Step 1: Add @EnableWebSecurity to enable Spring Security
    //Step 2: Add @Configuration to enable Spring Security Configuration
    //Step 3: extends from web security configurer adapter
    //Step 4: override the configure method with AuthenticationManagerBuilder to add users and roles
    //Step 5: create a bean of passwords encoder and use it in configure method for password encoding
    //Step 6: create a Override of http security and use it in configure method for security configuration
    //VERIFY --> /home,/login wont have security but /secured will have security

    
    @Override
    public void configure(AuthenticationManagerBuilder auth) throws Exception {

        auth.inMemoryAuthentication()
                .withUser("yog").password(passwordEncoder().encode("Meow@1")).roles("USER")
                .and()
                .withUser("Dis").password(passwordEncoder().encode("Meow@2")).roles("ADMIN")
                .and()
                .withUser("Dur").password(passwordEncoder().encode("Meow@3")).roles("USER", "ADMIN");
    }

    @Override
    public void configure(HttpSecurity http) throws Exception {
        http.authorizeRequests().antMatchers("/home", "login")
                .permitAll()
                .and()
                .authorizeRequests()
                .antMatchers("/secured").authenticated().and().httpBasic();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}

```

## **NOTE : Above example is with spring 2.X version if u want to do config on 3.X then we have to change few things as below .**

| **Old Spring Security 5 Syntax** | **New Spring Security 6 Syntax (Spring Boot 3.x)** | **Purpose** |
| --- | --- | --- |
| `.csrf().disable()` | **`.csrf(csrf -> csrf.disable())`** | Disables Cross-Site Request Forgery protection using the new Lambda DSL. |
| `.authorizeRequests()` | **`.authorizeHttpRequests()`** | The replacement method for configuring request-based authorization. |
| `.antMatchers(...)` | **`.requestMatchers(...)`** | The method for defining the path patterns to which the rules apply. |
| `.and()` | **Removed** (Replaced by Lambda DSL) | The new DSL allows chaining authorization rules fluidly within the `authorizeHttpRequests()` lambda, eliminating the need for `and()` to return to the `HttpSecurity` object. |
| `.httpBasic().and().build()` | **`.httpBasic(withDefaults()).build()`** | Uses the new Lambda DSL style, often simplified with `Customizer.withDefaults()` (or just `withDefaults()` if imported). |
- Step 4: config for spring 3.x

```java
package com.yog.test.springsecuritybasicauthentication.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class EMSUpdatedSecurityConfig {

    //Step 1: Add @EnableWebSecurity to enable Spring Security
    //Step 2: Add @Configuration to enable Spring Security Configuration
    //Step 3: Add user details service bean
    //Step 4: Add password encoder bean
    //Step 5: use bean of passwords encoder in userDetailsService method for password encoding
    //Step 6: create a securityFilterChain of http security and use it in configure method for security configuration
    //VERIFY --> /home,/login wont have security but /secured will have security

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        UserDetails USER = User.withUsername("yog").password(passwordEncoder.encode("Meow@1")).roles("USER").build();
        UserDetails ADMIN = User.withUsername("Dis").password(passwordEncoder.encode("Meow@2")).roles("ADMIN").build();
        UserDetails USER_AMIN = User.withUsername("Dur").password(passwordEncoder.encode("Meow@3")).roles("USER", "ADMIN").build();
        return new InMemoryUserDetailsManager(USER, ADMIN, USER_AMIN);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.csrf(csrf -> csrf.disable())
                // 1. Use authorizeHttpRequests() instead of authorizeRequests()
                .authorizeHttpRequests(authorize -> authorize
                        // 2. Use requestMatchers() instead of antMatchers()
                        // Combine all authorization rules into a single block
                        .requestMatchers("/home", "/login").permitAll()
                        .requestMatchers("/secured").authenticated()
                        .anyRequest().denyAll() // Good practice: deny anything not explicitly permitted or authenticated
                )
                // 3. Use Lambda DSL or withDefaults() for httpBasic
                .httpBasic(withDefaults()) // or .httpBasic(Customizer.withDefaults())
                .build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

```


## NOTE : `//@SpringBootApplication(exclude = {org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class})// when u dont want a default security configuration form page on UI u can exclude it by above line or in application.properties    #spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration`

## NOTE : `#When u enable default form login page and want to change u/n or password(limitted to one user if more use configuration level).#spring.security.user.name=Yog#spring.security.user.password=Meow@12345`