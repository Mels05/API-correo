package com.escom.enviocorreo.controller;

import com.escom.enviocorreo.dto.CorreoRequest;
import com.escom.enviocorreo.dto.CorreoResponse;
import com.escom.enviocorreo.service.CorreoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/email")
@Tag(name = "Correo", description = "Envío de correos con archivos adjuntos")
public class CorreoController {

    private final CorreoService correoService;

    public CorreoController(CorreoService correoService) {
        this.correoService = correoService;
    }

    @Operation(summary = "Enviar un correo con adjuntos",
            description = "Recibe los datos como multipart/form-data. Es obligatorio adjuntar al menos un archivo.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true,
                    content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE,
                            schema = @Schema(implementation = CorreoRequest.class))))
    @ApiResponse(responseCode = "200", description = "Correo enviado",
            content = @Content(schema = @Schema(implementation = CorreoResponse.class)))
    @ApiResponse(responseCode = "400", description = "Faltan datos, el correo no es válido o el archivo está vacío",
            content = @Content(mediaType = "application/problem+json", schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "413", description = "El archivo supera el tamaño máximo (10 MB)",
            content = @Content(mediaType = "application/problem+json", schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "500", description = "Falta configurar las credenciales de Gmail",
            content = @Content(mediaType = "application/problem+json", schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "502", description = "Gmail rechazó la conexión o el envío",
            content = @Content(mediaType = "application/problem+json", schema = @Schema(implementation = ProblemDetail.class)))
    @PostMapping(value = "/send", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<CorreoResponse> enviar(@Parameter(hidden = true) @Valid @ModelAttribute CorreoRequest request) {
        return ResponseEntity.ok(correoService.enviar(request));
    }
}
