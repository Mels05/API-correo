package com.escom.enviocorreo.dto;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

// Datos del formulario multipart/form-data
public record CorreoRequest(

        @Schema(description = "Correo del destinatario", example = "alumno@gmail.com",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "El destinatario es obligatorio")
        @Email(message = "El destinatario no tiene un formato de correo válido")
        String para,

        @Schema(description = "Asunto del correo", example = "Práctica de Spring Boot",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "El asunto es obligatorio")
        @Size(max = 150, message = "El asunto no puede tener más de 150 caracteres")
        String asunto,

        @Schema(description = "Cuerpo del mensaje (texto plano o HTML)",
                example = "Hola, te envío el archivo de la práctica.",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "El mensaje es obligatorio")
        String mensaje,

        @Schema(description = "Marcar en true si el mensaje está en HTML", defaultValue = "false")
        Boolean html,

        @ArraySchema(arraySchema = @Schema(description = "Uno o más archivos adjuntos (PDF, imagen, etc.), máximo 10 MB cada uno",
                requiredMode = Schema.RequiredMode.REQUIRED),
                schema = @Schema(type = "string", format = "binary"))
        @NotEmpty(message = "Debes adjuntar al menos un archivo")
        List<MultipartFile> adjuntos
) {
    public boolean esHtml() {
        return Boolean.TRUE.equals(html);
    }
}
