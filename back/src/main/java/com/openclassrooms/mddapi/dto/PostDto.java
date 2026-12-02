package com.openclassrooms.mddapi.dto;

import java.time.Instant;

/**
 * Article renvoyé au front (fil, création, page d'un article).
 *
 * @param id             identifiant de l'article
 * @param title          titre
 * @param content        contenu
 * @param createdAt      date de publication
 * @param authorUsername nom d'utilisateur de l'auteur
 * @param topicId        identifiant du thème
 * @param topicName      nom du thème
 */
public record PostDto(
        Long id,
        String title,
        String content,
        Instant createdAt,
        String authorUsername,
        Long topicId,
        String topicName) {
}
