package com.in28minutes.rest.webservices.restfulwebservices.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SpringSecurityConfiguration {
  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    // We are overwriting default spring security authentication
    // 1) All requests should be authenticated
    http.authorizeRequests(
      auth -> auth.anyRequest().authenticated()
    );
    // 2) If a request is not authenticated, a web page is shown
    http.httpBasic(Customizer.withDefaults());

    // disable CSRF -> POST, PUT
    http.csrf().disable();
    return http.build();
  }
}
