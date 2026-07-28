package com.in28minutes.rest.webservices.restfulwebservices.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
  info = @Info(
    title = "Restful Web Services",
    version = "1.0",
    description = "Personal project API for learning",
    contact = @Contact(name = "Sibulele", email = "sibulele@example.com"),
    license = @License(name = "Apache 2.0", url = "http://springdoc.org")
  ),
  servers = {
    @Server(url = "http://localhost:8080", description = "Local server")
  }
)
public class SwaggerConfig {

  @Bean
  public GroupedOpenApi v1Api() {
    return GroupedOpenApi.builder()
      .group("User API v1")
      .pathsToMatch("/v1/**")
      .addOpenApiCustomiser(openApi -> openApi.info(
        new io.swagger.v3.oas.models.info.Info()
          .title("User API - Version 1")
          .description("Endpoints for version 1 of the User API")
          .version("v1")
      ))
      .build();
  }

  @Bean
  public GroupedOpenApi v2Api() {
    return GroupedOpenApi.builder()
      .group("User API v2")
      .pathsToMatch("/v2/**")
      .addOpenApiCustomiser(openApi -> openApi.info(
        new io.swagger.v3.oas.models.info.Info()
          .title("User API - Version 2")
          .description("Endpoints for version 2 of the User API")
          .version("v2")
      ))
      .build();
  }
}
