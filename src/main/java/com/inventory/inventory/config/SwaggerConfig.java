package com.inventory.inventory.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {
    public OpenAPI customOpenApi(){
        return new OpenAPI()
            .info(new Info()
            .title("Inventory Api")
            .version("1.0")
            .description("Inventory Management Swagger Api"));
    }
}
