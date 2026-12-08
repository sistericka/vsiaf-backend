package com.vsiaf.backend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI vsiafOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("VSIAF - API REST")
                        .version("1.0.0")
                        .description(
                            "Sistema de Administración de Activos Fijos"
                        )
                        .contact(new Contact()
                                .name("Ericka Eveling Alejo Jacome")
                        )
                );
    }
}