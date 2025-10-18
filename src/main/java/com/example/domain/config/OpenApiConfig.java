package com.example.domain.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

  @Bean
  public OpenAPI domainServiceOpenAPI() {
    return new OpenAPI()
        .info(
            new Info()
                .title("Domain Service API")
                .description("RESTful API for Domain Service")
                .version("1.0.0"));
  }
}
