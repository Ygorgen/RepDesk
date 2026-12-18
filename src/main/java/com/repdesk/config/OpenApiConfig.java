package com.repdesk.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI CustomOpenApi() {
        return new OpenAPI()
                .info(new Info().title("RepDesk API")
                        .version("V1")
                        .description("API para gestão de assistência técnica, ordens de serviço e clientes.")
                        .contact(new Contact()
                                .name("Suporte RepDesk")
                                .email("contatoygorarjprofissional@gmail.com")));
    }
}
