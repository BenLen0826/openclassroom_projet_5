package com.openclassrooms.mddapi.controller;

import com.openclassrooms.mddapi.dto.CreatePostRequest;
import com.openclassrooms.mddapi.dto.PostDto;
import com.openclassrooms.mddapi.security.CurrentUser;
import com.openclassrooms.mddapi.service.PostService;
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

/** Articles : fil d'actualité, publication et consultation d'un article. */
@Tag(name = "Articles", description = "Fil d'actualité, publication et consultation des articles")
@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    /**
     * Fil d'actualité de l'utilisateur connecté, du plus récent au plus ancien.
     *
     * @param jwt token de l'utilisateur connecté
     * @return les articles des thèmes suivis (liste vide si aucun abonnement)
     */
    @Operation(summary = "Fil d'actualité",
            description = "Articles des thèmes suivis par l'utilisateur connecté, du plus récent au plus ancien. "
                    + "Le tri inverse est fait par le front.")
    @ApiResponse(responseCode = "200", description = "Articles du fil (vide si aucun abonnement)")
    @ApiResponse(responseCode = "401", description = "Token absent, invalide ou expiré (corps vide)",
            content = @Content)
    @GetMapping
    public List<PostDto> getFeed(@AuthenticationPrincipal Jwt jwt) {
        return postService.getFeed(CurrentUser.id(jwt));
    }

    /**
     * Publication : l'auteur est déduit du token, la date est mise par le serveur.
     *
     * @param jwt     token de l'utilisateur connecté
     * @param request thème, titre et contenu de l'article
     * @return l'article créé
     */
    @Operation(summary = "Publier un article",
            description = "Thème, titre et contenu. L'auteur est l'utilisateur connecté et la date est fixée "
                    + "par le serveur : ils ne sont pas envoyés.")
    @ApiResponse(responseCode = "201", description = "Article créé")
    @ApiResponse(responseCode = "400", description = "Champ invalide (détail par champ dans `errors`)",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "401", description = "Token absent, invalide ou expiré (corps vide)",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Thème introuvable",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PostDto create(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody CreatePostRequest request) {
        return postService.create(CurrentUser.id(jwt), request);
    }

    /**
     * Un article, quel que soit son thème ; {@code 404} s'il n'existe pas.
     *
     * @param id identifiant de l'article
     * @return l'article demandé
     */
    @Operation(summary = "Consulter un article", description = "Thème, titre, auteur, date et contenu de l'article.")
    @ApiResponse(responseCode = "200", description = "Article trouvé")
    @ApiResponse(responseCode = "401", description = "Token absent, invalide ou expiré (corps vide)",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Article introuvable",
            content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    @GetMapping("/{id}")
    public PostDto getById(@PathVariable Long id) {
        return postService.getById(id);
    }
}
