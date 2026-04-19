package com.phantom.api.exception;

/**
 * Excepción lanzada cuando un recurso no existe en la base de datos
 */
public class RecursoNoEncontradoException extends RuntimeException {

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }

    public RecursoNoEncontradoException(String recurso, Long id) {
        super(recurso + " con ID " + id + " no encontrado");
    }
}
