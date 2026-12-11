package com.escom.enviocorreo.service;

import com.escom.enviocorreo.dto.CorreoRequest;
import com.escom.enviocorreo.dto.CorreoResponse;

public interface CorreoService {

    CorreoResponse enviar(CorreoRequest request);
}
