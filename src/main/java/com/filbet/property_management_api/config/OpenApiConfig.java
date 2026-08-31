package com.filbet.property_management_api.config;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI propertyManagementOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Property Management API")
                        .description("REST API for managing properties")
                        .version("1.0.0"));
    }
}
