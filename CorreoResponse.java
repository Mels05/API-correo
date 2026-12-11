package com.escom.enviocorreo.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "Respuesta cuando el correo se envía correctamente")
public record CorreoResponse(
        @Schema(example = "ENVIADO") String estado,
        @Schema(example = "alumno@gmail.com") String para,
        @Schema(example = "[\"practica.pdf\"]") List<String> adjuntos,
        @Schema(example = "2026-12-11T15:30:00") LocalDateTime fecha
) {
}
