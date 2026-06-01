package com.example.datamesh.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Privacy-Preserving Healthcare Data Mesh API")
                        .version("1.0.0")
                        .description("A prototype architecture for privacy-preserving healthcare data sharing using Data Mesh principles, De-ID gates, FHIR-like APIs, and dynamic masking.")
                        .contact(new Contact().name("Data Mesh Team")));
    }
}
