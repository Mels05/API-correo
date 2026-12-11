package com.escom.enviocorreo;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(info = @Info(
        title = "API Envío de Correo",
        version = "1.0",
        description = "Envía correos electrónicos con uno o más archivos adjuntos a través de Gmail SMTP."))
@SpringBootApplication
public class EnvioCorreoApplication {

    public static void main(String[] args) {
        SpringApplication.run(EnvioCorreoApplication.class, args);
    }
}
