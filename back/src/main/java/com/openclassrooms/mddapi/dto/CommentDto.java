package com.openclassrooms.mddapi.dto;

import java.time.Instant;

/**
 * Commentaire renvoyé au front.
 *
 * @param id             identifiant du commentaire
 * @param content        texte du commentaire
 * @param createdAt      date de publication
 * @param authorUsername nom d'utilisateur de l'auteur
 */
public record CommentDto(Long id, String content, Instant createdAt, String authorUsername) {
}
