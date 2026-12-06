package com.example.mssmartqueue.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI smartQueueOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Smart Queue API")
                        .description("NV ProjectLab — Queue management REST API for a service center")
                        .version("1.0.0"));
    }
}