package com.danielr.desafio.shared.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI fleetMonitorOpenApi() {

        return new OpenAPI()
                .info(
                        new Info()
                                .title("Desafio Tecnico API")
                                .description(
                                        "API monitoreo gps"
                                )
                                .version("v1")
                );

    }

}
