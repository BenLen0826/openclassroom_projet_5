package com.openclassrooms.mddapi.dto;

/**
 * Réponse de l'inscription et de la connexion : le JWT à envoyer ensuite.
 *
 * @param token JWT à envoyer dans l'en-tête {@code Authorization} des requêtes suivantes
 */
public record AuthResponse(String token) {
}
