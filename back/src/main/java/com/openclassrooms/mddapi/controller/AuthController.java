package com.openclassrooms.mddapi.controller;

import com.openclassrooms.mddapi.dto.AuthResponse;
import com.openclassrooms.mddapi.dto.LoginRequest;
import com.openclassrooms.mddapi.dto.RegisterRequest;
import com.openclassrooms.mddapi.service.AuthService;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * Inscription et connexion : les deux seules routes métier publiques (sans token).
 * <p>
 * {@code @SecurityRequirements} vide : Swagger n'y envoie pas le token, un token périmé saisi
 * dans « Authorize » ferait sinon refuser la connexion.
 */
@Tag(name = "Authentification", description = "Inscription et connexion : routes publiques qui renvoient le token JWT")
@SecurityRequirements
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * Inscription : l'utilisateur est connecté directement (token renvoyé).
     *
     * @param request nom d'utilisateur, e-mail et mot de passe
     * @return le token JWT du nouveau compte
     */
    @Operation(summary = "Créer un compte",
            description = "Inscrit l'utilisateur et le connecte directement : la réponse contient son token JWT. "
                    + "Mot de passe : au moins 8 caractères, dont 1 chiffre, 1 minuscule, 1 majuscule et 1 caractère spécial.")
    @ApiResponse(responseCode = "201", description = "Compte créé, token renvoyé")
    @ApiResponse(responseCode = "400", description = "Champ invalide (détail par champ dans `errors`)",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "409", description = "E-mail ou nom d'utilisateur déjà utilisé",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    /**
     * Connexion par e-mail ou nom d'utilisateur.
     *
     * @param request identifiant (e-mail ou nom d'utilisateur) et mot de passe
     * @return le token JWT de l'utilisateur
     */
    @Operation(summary = "Se connecter",
            description = "Connexion par e-mail ou nom d'utilisateur (champ `identifier`) et mot de passe. "
                    + "Le token renvoyé est valable 7 jours.")
    @ApiResponse(responseCode = "200", description = "Connexion réussie, token renvoyé")
    @ApiResponse(responseCode = "400", description = "Champ manquant",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "401", description = "Identifiant ou mot de passe incorrect",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
