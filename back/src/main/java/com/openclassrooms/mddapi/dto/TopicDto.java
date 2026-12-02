package com.openclassrooms.mddapi.dto;

/**
 * Thème renvoyé au front.
 *
 * @param id          identifiant du thème
 * @param name        nom du thème
 * @param description description du thème
 * @param subscribed {@code true} si l'utilisateur connecté suit ce thème
 */
public record TopicDto(Long id, String name, String description, boolean subscribed) {
}
