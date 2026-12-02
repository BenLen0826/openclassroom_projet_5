package com.openclassrooms.mddapi.repository;

import com.openclassrooms.mddapi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.Set;

/**
 * Accès aux comptes (Spring Data JPA) : recherche par e-mail ou nom d'utilisateur (sans tenir compte
 * de la casse pour le nom), vérification d'unicité à l'inscription et à la modification du profil,
 * et lecture des identifiants des thèmes suivis.
 */
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Indique si un compte utilise cet e-mail. L'e-mail est enregistré en minuscules : la comparaison
     * exacte suffit.
     *
     * @param email e-mail, en minuscules
     * @return {@code true} si un compte l'utilise
     */
    boolean existsByEmail(String email);

    /**
     * Indique si un compte utilise ce nom d'utilisateur, sans tenir compte de la casse.
     *
     * @param username nom d'utilisateur
     * @return {@code true} si un compte l'utilise
     */
    boolean existsByUsernameIgnoreCase(String username);

    /**
     * Indique si un autre compte utilise cet e-mail. Utilisé par la modification du profil : garder
     * son propre e-mail n'est pas un conflit.
     *
     * @param email e-mail, en minuscules
     * @param id    identifiant du compte à exclure (celui qui se modifie)
     * @return {@code true} si un autre compte l'utilise
     */
    boolean existsByEmailAndIdNot(String email, Long id);

    /**
     * Indique si un autre compte utilise ce nom d'utilisateur, sans tenir compte de la casse.
     *
     * @param username nom d'utilisateur
     * @param id       identifiant du compte à exclure (celui qui se modifie)
     * @return {@code true} si un autre compte l'utilise
     */
    boolean existsByUsernameIgnoreCaseAndIdNot(String username, Long id);

    /**
     * Compte associé à cet e-mail (comparaison exacte).
     *
     * @param email e-mail, en minuscules
     * @return le compte, ou vide s'il n'existe pas
     */
    Optional<User> findByEmail(String email);

    /**
     * Compte associé à ce nom d'utilisateur, sans tenir compte de la casse.
     *
     * @param username nom d'utilisateur
     * @return le compte, ou vide s'il n'existe pas
     */
    Optional<User> findByUsernameIgnoreCase(String username);

    /**
     * Ids des thèmes suivis, en une requête (sans charger les thèmes eux-mêmes).
     *
     * @param userId identifiant de l'utilisateur
     * @return les identifiants des thèmes suivis (vide si aucun)
     */
    @Query("select t.id from User u join u.subscriptions t where u.id = :userId")
    Set<Long> findSubscribedTopicIds(@Param("userId") Long userId);
}
