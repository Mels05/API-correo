package com.escom.enviocorreo.exception;

public class CorreoException extends RuntimeException {

    public CorreoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
