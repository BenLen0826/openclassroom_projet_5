package com.openclassrooms.mddapi.exception;

/** Thème demandé inexistant, renvoyé en {@code 404}. */
public class TopicNotFoundException extends RuntimeException {

    /** Crée l'exception avec un message fixe. */
    public TopicNotFoundException() {
        super("Thème introuvable.");
    }
}
