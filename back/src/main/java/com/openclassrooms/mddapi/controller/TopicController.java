package com.openclassrooms.mddapi.controller;

import com.openclassrooms.mddapi.dto.TopicDto;
import com.openclassrooms.mddapi.security.CurrentUser;
import com.openclassrooms.mddapi.service.TopicService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Thèmes : la liste complète, avec l'état d'abonnement de l'utilisateur connecté. */
@Tag(name = "Thèmes", description = "Thèmes de la programmation auxquels on peut s'abonner")
@RestController
@RequestMapping("/api/topics")
@RequiredArgsConstructor
public class TopicController {

    private final TopicService topicService;

    /**
     * Tous les thèmes, chacun avec {@code subscribed} pour l'utilisateur connecté (déduit du token,
     * jamais d'un paramètre de la requête).
     *
     * @param jwt token de l'utilisateur connecté
     * @return tous les thèmes, avec leur état d'abonnement
     */
    @Operation(summary = "Lister les thèmes",
            description = "Tous les thèmes ; `subscribed` indique si l'utilisateur connecté y est abonné.")
    @ApiResponse(responseCode = "200", description = "Liste des thèmes")
    @ApiResponse(responseCode = "401", description = "Token absent, invalide ou expiré (corps vide)",
            content = @Content)
    @GetMapping
    public List<TopicDto> getAllTopics(@AuthenticationPrincipal Jwt jwt) {
        return topicService.getAllTopics(CurrentUser.id(jwt));
    }
}
