package com.in28minutes.rest.webservices.restfulwebservices.config;

import org.springdoc.core.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
//@EnableSwagger2
public class SwaggerConfig {
    @Bean
    public GroupedOpenApi v1Api() {
        return GroupedOpenApi.builder().group("api-v1").pathsToMatch("/v1/**").build();
    }

    @Bean
    public GroupedOpenApi v2Api() {
        return GroupedOpenApi.builder().group("api-v2").pathsToMatch("/v2/**").build();
    }
}
