package com.openclassrooms.mddapi.controller;

import com.openclassrooms.mddapi.security.CurrentUser;
import com.openclassrooms.mddapi.service.SubscriptionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** Abonnements de l'utilisateur connecté (« me » : déduit du token, jamais de l'URL). */
@Tag(name = "Abonnements", description = "Abonnement et désabonnement de l'utilisateur connecté à un thème")
@RestController
@RequestMapping("/api/users/me/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    /**
     * Abonnement à un thème ({@code 204}) ; déjà abonné : sans effet ; {@code 404} si le thème n'existe pas.
     *
     * @param jwt     token de l'utilisateur connecté
     * @param topicId identifiant du thème
     */
    @Operation(summary = "S'abonner à un thème", description = "Sans effet si l'utilisateur est déjà abonné.")
    @ApiResponse(responseCode = "204", description = "Abonnement enregistré (ou déjà existant)")
    @ApiResponse(responseCode = "401", description = "Token absent, invalide ou expiré (corps vide)",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Thème introuvable",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @PostMapping("/{topicId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void subscribe(@AuthenticationPrincipal Jwt jwt, @PathVariable Long topicId) {
        subscriptionService.subscribe(CurrentUser.id(jwt), topicId);
    }

    /**
     * Désabonnement d'un thème ({@code 204}) ; {@code 404} si le thème n'existe pas.
     *
     * @param jwt     token de l'utilisateur connecté
     * @param topicId identifiant du thème
     */
    @Operation(summary = "Se désabonner d'un thème", description = "Sans effet si l'utilisateur n'était pas abonné.")
    @ApiResponse(responseCode = "204", description = "Désabonnement enregistré")
    @ApiResponse(responseCode = "401", description = "Token absent, invalide ou expiré (corps vide)",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Thème introuvable",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @DeleteMapping("/{topicId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void unsubscribe(@AuthenticationPrincipal Jwt jwt, @PathVariable Long topicId) {
        subscriptionService.unsubscribe(CurrentUser.id(jwt), topicId);
    }
}
