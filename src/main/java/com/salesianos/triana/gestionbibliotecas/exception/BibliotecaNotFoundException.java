package com.salesianos.triana.gestionbibliotecas.exception;

public class BibliotecaNotFoundException extends RuntimeException {
    public BibliotecaNotFoundException(String message) {
        super(message);
    }
}