package com.openclassrooms.mddapi.dto;

/**
 * Profil de l'utilisateur connecté (jamais de mot de passe, même haché).
 *
 * @param id       identifiant du compte
 * @param username nom d'utilisateur
 * @param email    e-mail
 */
public record UserDto(Long id, String username, String email) {
}
