package com.example.library.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
  @Bean
  public OpenAPI customOpenAPI() {
    return new OpenAPI()
        .info(new Info()
            .title("Library Management API")
            .version("1.0.0")
            .description("A demo Library Management API with Authors and Books. Includes validation, pagination and example payloads.")
            .contact(new Contact().name("API Support").email("support@example.com")))
        .externalDocs(new ExternalDocumentation().description("RESTful API Task").url("https://example.com/docs"));
  }
}
