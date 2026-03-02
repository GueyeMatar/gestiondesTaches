package com.tache.gestiondestache.exception;

public class TacheNotFoundException extends RuntimeException {
    public TacheNotFoundException(String message) {
        super(message);
    }
}
