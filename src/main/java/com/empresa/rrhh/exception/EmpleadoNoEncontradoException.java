package com.empresa.rrhh.exception;

public class EmpleadoNoEncontradoException extends RuntimeException {

    public EmpleadoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
