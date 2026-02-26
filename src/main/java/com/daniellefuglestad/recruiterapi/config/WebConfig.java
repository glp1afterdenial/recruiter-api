package com.daniellefuglestad.recruiterapi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                    .allowedOrigins(
                        "https://daniellefuglestad.dev",
                        "https://www.daniellefuglestad.dev",
                        "https://recruiter-api.onrender.com",
                        "http://localhost:1313",
                        "http://localhost:3000",
                        "http://localhost:8080"
                    )
                    .allowedMethods("GET");
            }
        };
    }
}
