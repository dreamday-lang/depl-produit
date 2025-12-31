package com.example.appproduit.Config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Produit")
                        .description("Documentation de l'API pour gérer les produits")
                        .version("1.0")
                        .contact(new Contact()
                                .name("Votre Nom")
                                .email("votre.email@example.com")));
    }
}