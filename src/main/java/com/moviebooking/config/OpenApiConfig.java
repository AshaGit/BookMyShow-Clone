package com.moviebooking.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI movieBookingOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Movie Booking Platform API")
                        .description("Online movie ticket booking platform for B2B (theatre partners) and B2C (end customers)")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Movie Booking Team")));
    }
}
