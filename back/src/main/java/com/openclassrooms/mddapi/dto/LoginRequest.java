package com.openclassrooms.mddapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Données du formulaire de connexion.
 * <p>
 * Pas de règle de mot de passe ici : seules l'inscription et la modification du
 * profil l'imposent.
 *
 * @param identifier e-mail ou nom d'utilisateur (255 caractères au plus, comme la colonne de l'e-mail :
 *                   évite deux recherches en base sur une valeur démesurée)
 * @param password   mot de passe (obligatoire)
 */
public record LoginRequest(
        @NotBlank(message = "L'identifiant est obligatoire.")
        @Size(max = 255, message = "L'identifiant ne doit pas dépasser 255 caractères.")
        String identifier,

        @NotBlank(message = "Le mot de passe est obligatoire.")
        String password) {

    /** Retire les espaces autour de l'identifiant ; le mot de passe est gardé tel quel. */
    public LoginRequest {
        identifier = identifier == null ? null : identifier.strip();
    }

    /** Sans le mot de passe : un record l'afficherait sinon dans un log ou une trace. */
    @Override
    public String toString() {
        return "LoginRequest[identifier=" + identifier + ", password=***]";
    }
}
