package com.openclassrooms.mddapi.controller;

import com.openclassrooms.mddapi.dto.CommentDto;
import com.openclassrooms.mddapi.dto.CreateCommentRequest;
import com.openclassrooms.mddapi.security.CurrentUser;
import com.openclassrooms.mddapi.service.CommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Commentaires d'un article : endpoint séparé, seule la liste est rechargée après un ajout. */
@Tag(name = "Commentaires", description = "Commentaires d'un article (pas de sous-commentaires)")
@RestController
@RequestMapping("/api/posts/{postId}/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    /**
     * Commentaires de l'article, du plus ancien au plus récent ; {@code 404} si l'article n'existe pas.
     *
     * @param postId identifiant de l'article
     * @return les commentaires de l'article (liste vide si aucun)
     */
    @Operation(summary = "Lister les commentaires d'un article", description = "Commentaires du plus ancien au plus récent.")
    @ApiResponse(responseCode = "200", description = "Liste des commentaires (vide si aucun)")
    @ApiResponse(responseCode = "401", description = "Token absent, invalide ou expiré (corps vide)",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Article introuvable",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @GetMapping
    public List<CommentDto> getComments(@PathVariable Long postId) {
        return commentService.getForPost(postId);
    }

    /**
     * Ajout d'un commentaire : l'auteur est déduit du token, la date est mise par le serveur.
     *
     * @param jwt     token de l'utilisateur connecté
     * @param postId  identifiant de l'article commenté
     * @param request contenu du commentaire
     * @return le commentaire créé
     */
    @Operation(summary = "Commenter un article",
            description = "L'auteur est l'utilisateur connecté et la date est fixée par le serveur : "
                    + "ils ne sont pas envoyés.")
    @ApiResponse(responseCode = "201", description = "Commentaire créé")
    @ApiResponse(responseCode = "400", description = "Contenu vide ou trop long (20 000 caractères au plus)",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "401", description = "Token absent, invalide ou expiré (corps vide)",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Article introuvable",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CommentDto create(@AuthenticationPrincipal Jwt jwt, @PathVariable Long postId,
                             @Valid @RequestBody CreateCommentRequest request) {
        return commentService.create(CurrentUser.id(jwt), postId, request);
    }
}
