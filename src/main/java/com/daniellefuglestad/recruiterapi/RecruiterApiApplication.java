package com.daniellefuglestad.recruiterapi;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
    info = @Info(
        title = "Recruiter API — Danielle Fuglestad",
        version = "1.0.0",
        description = "Public REST API serving structured professional info — experience, education, skills, projects, and more.",
        contact = @Contact(name = "Danielle Fuglestad", url = "https://daniellefuglestad.dev")
    )
)
public class RecruiterApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(RecruiterApiApplication.class, args);
    }
}
