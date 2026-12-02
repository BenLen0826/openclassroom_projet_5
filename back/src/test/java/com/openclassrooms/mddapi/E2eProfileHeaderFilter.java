package com.openclassrooms.mddapi;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Signale l'API de test end-to-end : chaque réponse porte l'en-tête {@code X-MDD-Profile: e2e}.
 * <p>
 * Avant de lancer les tests, Cypress vérifie cet en-tête : si c'est l'API normale (base MySQL)
 * qui répond sur le port 8080, les tests s'arrêtent au lieu d'écrire dans la base.
 * Classe de test, active seulement avec le profil {@code e2e} : l'application livrée ne la contient pas.
 */
@Component
@Profile("e2e")
class E2eProfileHeaderFilter extends OncePerRequestFilter {

    static final String HEADER = "X-MDD-Profile";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        response.setHeader(HEADER, "e2e");
        chain.doFilter(request, response);
    }
}
