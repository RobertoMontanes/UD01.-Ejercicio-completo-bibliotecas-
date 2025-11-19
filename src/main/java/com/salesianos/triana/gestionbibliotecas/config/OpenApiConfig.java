package com.salesianos.triana.gestionbibliotecas.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "API de Gestión de Bibliotecas",
                description = "API REST para gestionar bibliotecas públicas",
                version = "1.0.0"
        )
)
public class OpenApiConfig {}