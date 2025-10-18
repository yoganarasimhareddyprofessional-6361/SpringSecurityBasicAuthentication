package com.yog.test.springsecuritybasicauthentication.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

//@Configuration
//@EnableWebSecurity
//NOTE : this is only for spring 2.X version
public class EMSSecurityConfig /*extends WebSecurityConfigurerAdapter */ {

    //Step 1: Add @EnableWebSecurity to enable Spring Security
    //Step 2: Add @Configuration to enable Spring Security Configuration
    //Step 3: extends from web security configurer adapter
    //Step 4: override the configure method with AuthenticationManagerBuilder to add users and roles
    //Step 5: create a bean of passwords encoder and use it in configure method for password encoding
    //Step 6: create a Override of http security and use it in configure method for security configuration
    //VERIFY --> /home,/login wont have security but /secured will have security


//    @Override
//    public void configure(AuthenticationManagerBuilder auth) throws Exception {
//
//        auth.inMemoryAuthentication()
//                .withUser("yog").password(passwordEncoder().encode("Meow@1")).roles("USER")
//                .and()
//                .withUser("Dis").password(passwordEncoder().encode("Meow@2")).roles("ADMIN")
//                .and()
//                .withUser("Dur").password(passwordEncoder().encode("Meow@3")).roles("USER", "ADMIN");
//    }
//
//    @Override
//    public void configure(HttpSecurity http) throws Exception {
//        http.authorizeRequests().antMatchers("/home", "/login")
//                .permitAll()
//                .and()
//                .authorizeRequests()
//                .antMatchers("/secured").authenticated().and().httpBasic();
//    }
//
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }


}
