package com.api.servico02;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@SpringBootApplication
@OpenAPIDefinition(
    info = @Info(
        title = "API REST com Swagger e JWT",
        version = "1.0.0",
        description = "API REST de exemplo com autenticação JWT e documentação Swagger"
    )
)
public class Servico02Application {
    public static void main(String[] args) {
        SpringApplication.run(Servico02Application.class, args);
    }
}