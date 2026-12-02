package com.openclassrooms.mddapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Données du formulaire de création d'un article. L'auteur et la date n'en font pas
 * partie : ils sont définis par le serveur (champs inconnus ignorés par Jackson).
 *
 * @param topicId identifiant du thème de l'article (obligatoire)
 * @param title   titre (obligatoire, 255 caractères au plus)
 * @param content contenu (obligatoire, 20 000 caractères au plus)
 */
public record CreatePostRequest(
        @NotNull(message = "Le thème est obligatoire.")
        Long topicId,

        @NotBlank(message = "Le titre est obligatoire.")
        @Size(max = 255, message = "Le titre ne doit pas dépasser 255 caractères.")
        String title,

        @NotBlank(message = "Le contenu est obligatoire.")
        // Colonne TEXT de MySQL : 65 535 octets. @Size compte en unités UTF-16 (un emoji en vaut 2) :
        // 3 octets au plus par unité, soit 60 000 octets pour 20 000 unités, qui tiennent toujours.
        // Au-delà : 400 au lieu d'une erreur 500.
        @Size(max = 20_000, message = "Le contenu ne doit pas dépasser 20 000 caractères.")
        String content) {

    /** Retire les espaces autour du titre ; le contenu est gardé tel quel (mise en page). */
    public CreatePostRequest {
        title = title == null ? null : title.strip();
    }
}
