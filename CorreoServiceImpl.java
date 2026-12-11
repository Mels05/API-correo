package com.escom.enviocorreo.service;

import com.escom.enviocorreo.dto.CorreoRequest;
import com.escom.enviocorreo.dto.CorreoResponse;
import com.escom.enviocorreo.exception.CorreoException;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class CorreoServiceImpl implements CorreoService {

    private final JavaMailSender mailSender;
    private final String remitente;

    public CorreoServiceImpl(JavaMailSender mailSender,
                             @Value("${spring.mail.username}") String remitente) {
        this.mailSender = mailSender;
        this.remitente = remitente;
    }

    @Override
    public CorreoResponse enviar(CorreoRequest request) {
        validarAdjuntos(request.adjuntos());

        try {
            MimeMessage mensaje = mailSender.createMimeMessage();
            // true = mensaje multipart, necesario para poder adjuntar archivos
            MimeMessageHelper helper = new MimeMessageHelper(mensaje, true, "UTF-8");
            helper.setFrom(remitente);
            helper.setTo(request.para());
            helper.setSubject(request.asunto());
            helper.setText(request.mensaje(), request.esHtml());

            List<String> nombres = new ArrayList<>();
            for (MultipartFile archivo : request.adjuntos()) {
                String nombre = nombreDe(archivo);
                String tipo = archivo.getContentType() != null ? archivo.getContentType() : "application/octet-stream";
                helper.addAttachment(nombre, archivo, tipo);
                nombres.add(nombre);
            }

            mailSender.send(mensaje);
            return new CorreoResponse("ENVIADO", request.para(), nombres, LocalDateTime.now());

        } catch (MessagingException | MailException e) {
            throw new CorreoException("No se pudo enviar el correo, revisa la configuración SMTP", e);
        }
    }

    private void validarAdjuntos(List<MultipartFile> adjuntos) {
        if (remitente == null || remitente.isBlank()) {
            throw new IllegalStateException("Falta configurar la variable de entorno GMAIL_USER");
        }
        if (adjuntos == null || adjuntos.isEmpty()) {
            throw new IllegalArgumentException("Debes adjuntar al menos un archivo");
        }
        for (MultipartFile archivo : adjuntos) {
            if (archivo.isEmpty()) {
                throw new IllegalArgumentException("El archivo " + nombreDe(archivo) + " está vacío");
            }
        }
    }

    private String nombreDe(MultipartFile archivo) {
        String nombre = archivo.getOriginalFilename();
        return (nombre == null || nombre.isBlank()) ? "adjunto" : nombre;
    }
}
