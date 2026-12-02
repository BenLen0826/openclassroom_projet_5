package com.openclassrooms.mddapi.controller;

import com.openclassrooms.mddapi.dto.UpdateProfileRequest;
import com.openclassrooms.mddapi.dto.UserDto;
import com.openclassrooms.mddapi.security.CurrentUser;
import com.openclassrooms.mddapi.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ProblemDetail;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Profil de l'utilisateur connecté (« me » : déduit du token, jamais de l'URL). */
@Tag(name = "Profil", description = "Profil de l'utilisateur connecté")
@RestController
@RequestMapping("/api/users/me")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * Profil de l'utilisateur connecté (id, nom et e-mail, jamais le mot de passe).
     *
     * @param jwt token de l'utilisateur connecté
     * @return le profil de l'utilisateur
     */
    @Operation(summary = "Consulter son profil", description = "Identifiant, nom d'utilisateur et e-mail (jamais le mot de passe).")
    @ApiResponse(responseCode = "200", description = "Profil de l'utilisateur connecté")
    @ApiResponse(responseCode = "401", description = "Token absent, invalide ou expiré (corps vide)",
            content = @Content)
    @GetMapping
    public UserDto getMe(@AuthenticationPrincipal Jwt jwt) {
        return userService.getMe(CurrentUser.id(jwt));
    }

    /**
     * Modification du profil ; mot de passe vide = inchangé. {@code 400} si un champ est invalide,
     * {@code 409} si le nom ou l'e-mail est déjà pris par un autre compte.
     *
     * @param jwt     token de l'utilisateur connecté
     * @param request nouveau nom, nouvel e-mail et, si besoin, nouveau mot de passe
     * @return le profil modifié
     */
    @Operation(summary = "Modifier son profil",
            description = "Nom d'utilisateur, e-mail et, si besoin, mot de passe (vide = inchangé). Le token reste valable.")
    @ApiResponse(responseCode = "200", description = "Profil mis à jour")
    @ApiResponse(responseCode = "400", description = "Champ invalide (détail par champ dans `errors`)",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "401", description = "Token absent, invalide ou expiré (corps vide)",
            content = @Content)
    @ApiResponse(responseCode = "409", description = "E-mail ou nom d'utilisateur déjà pris par un autre compte",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @PutMapping
    public UserDto updateMe(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody UpdateProfileRequest request) {
        return userService.updateMe(CurrentUser.id(jwt), request);
    }
}
