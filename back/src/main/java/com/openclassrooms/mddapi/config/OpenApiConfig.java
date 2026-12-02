package com.openclassrooms.mddapi.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

/**
 * Documentation Swagger : déclare l'authentification par JWT, ce qui ajoute le
 * bouton « Authorize » dans Swagger UI pour essayer les routes protégées.
 * Les routes publiques (inscription, connexion) fonctionnent sans token.
 * La description de l'API s'affiche en tête de Swagger UI ({@code /swagger-ui.html}).
 */
@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "MDD API",
                version = "v1",
                description = """
                        API REST du réseau social MDD (Monde de Dév).

                        **Authentification** : appeler `POST /api/auth/register` ou `POST /api/auth/login`, \
                        copier le `token` de la réponse, puis le coller dans « Authorize » (sans le mot `Bearer`). \
                        Toutes les autres routes exigent ce token.

                        **Erreurs** : les codes 400, 404 et 409 renvoient un objet `ProblemDetail` (RFC 9457) \
                        avec un message en français ; une erreur de validation liste les champs en cause dans `errors`. \
                        Un 401 dû au token (absent, invalide ou expiré) a un corps vide.
                        """),
        security = @SecurityRequirement(name = "bearerAuth"))
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT")
public class OpenApiConfig {
}
