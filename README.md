# MDD (Monde de Dév)

MDD est un réseau social pour développeurs : on s'y abonne à des thèmes de programmation, on consulte un fil d'actualité des articles de ces thèmes, on publie des articles et on les commente. Ce dépôt contient le MVP, destiné à un déploiement interne.

Utilisateurs : voir la [FAQ](JUSTIFICATION_CHOIX_TECHNIQUES.md#41-faq-utilisateur) (utilisation de l'application, erreurs courantes et solutions).

## Démarrage rapide

### Prérequis

| Outil | Version |
|-------|---------|
| Java (JDK) | 21 |
| Node.js | 22.22.3 ou plus récent (branche 22), ou 24.15 ou plus récent : exigence d'Angular 22 |
| npm | 11 |
| MySQL | 8 ou plus récent |

Maven n'est pas à installer : le back fournit son wrapper (`mvnw`).

### Organisation du dépôt

```
├── back/      API REST Spring Boot (Java 21, Maven)
├── front/     Application Angular 22
├── docs/      Maquettes, charte graphique, plans de test, captures et rapports
├── JUSTIFICATION_CHOIX_TECHNIQUES.md   Documentation et rapport du projet
└── README.md
```

### Lancer l'application

1. **Base de données** : créer la base et son compte (voir [Base de données](#base-de-données)), une seule fois.
2. **API** : configurer `back/.env` (voir [Configuration](#configuration)), puis lancer `./mvnw spring-boot:run` depuis `back/`. L'API répond sur `http://localhost:8080`.
3. **Front** : depuis `front/`, `npm install` (la première fois), puis `npm start`. L'application s'ouvre sur `http://localhost:4200`.

Pour essayer l'application avec des comptes déjà remplis, lancer l'API avec le profil `dev` (voir [Données de démonstration](#données-de-démonstration-profil-dev-uniquement)).

### Documentation du projet

| Document | Contenu |
|----------|---------|
| [JUSTIFICATION_CHOIX_TECHNIQUES.md](JUSTIFICATION_CHOIX_TECHNIQUES.md) | Architecture, choix techniques justifiés, modèle de données, rapports de tests, de performance et de revue technique, FAQ, supervision de l'IA, annexes (captures, maquettes, données) |
| [Documentation de l'API](#documentation-de-lapi) | Endpoints et Swagger UI |
| [docs/tests/securite.md](docs/tests/securite.md) | Protections de l'application et test qui prouve chacune d'elles |
| [docs/tests/e2e.md](docs/tests/e2e.md) | Plan des tests end-to-end (Cypress) |
| [docs/maquettes/charte-graphique.md](docs/maquettes/charte-graphique.md) | Couleurs, polices et tailles relevées dans les maquettes |
| [docs/maquettes/maquettes-mdd.pdf](docs/maquettes/maquettes-mdd.pdf) | Maquettes des écrans (desktop et mobile) |

La Javadoc du back se génère avec `./mvnw javadoc:javadoc` (depuis `back/`), dans `back/target/reports/apidocs/index.html`.

## Back

API Spring Boot 4.1 (Java 21), dans le dossier `back/`.

### Base de données

Prérequis : MySQL 8 ou plus récent. Le script `back/sql/init-database.sql` crée la base `mdd` (utf8mb4) et le compte `mdd_user`, limité à cette base et aux seuls droits dont l'API a besoin.

> ⚠️ Avant de le lancer, remplacer `CHANGER_MOI` dans le script par le mot de passe choisi pour `mdd_user` (le même que `DB_PASSWORD` dans `back/.env`), sans commiter cette modification.

Il se lance une fois en root, depuis la racine du projet. Dans le client `mysql` connecté en root (`mysql -u root -p`) :

```
SOURCE back/sql/init-database.sql
```

Les tables ne sont pas créées par le script : Hibernate les génère au démarrage de l'API.

### Configuration

Les identifiants de la base et la clé JWT sont lus dans des variables d'environnement. Pour un usage local :

1. Copier `back/.env.example` en `back/.env` (ce fichier est ignoré par Git).
2. Renseigner `DB_USERNAME`, `DB_PASSWORD` et `JWT_SECRET` (au moins 32 caractères).

| Variable | Rôle | Valeur par défaut |
|----------|------|-------------------|
| `DB_URL` | Adresse JDBC de la base | `jdbc:mysql://localhost:3306/mdd` |
| `DB_USERNAME`, `DB_PASSWORD` | Compte MySQL de l'API (`mdd_user`) | aucune (obligatoires) |
| `JWT_SECRET` | Clé de signature des tokens, au moins 32 caractères : l'API refuse de démarrer sinon | aucune (obligatoire) |
| `SERVER_PORT` | Port de l'API | `8080` |
| `CORS_ALLOWED_ORIGIN` | Seule origine autorisée à appeler l'API (adresse du front) | `http://localhost:4200` |

Une variable définie dans le système est prioritaire sur le fichier `.env`.

### Commandes (depuis `back/`)

| Commande | Rôle |
|----------|------|
| `./mvnw spring-boot:run` | Lance l'API sur `http://localhost:8080` |
| `./mvnw spring-boot:run "-Dspring-boot.run.profiles=dev"` | Idem, avec les données de démonstration (voir ci-dessous). Les guillemets sont **obligatoires sous PowerShell** (`.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=dev"`), qui couperait sinon l'argument au niveau du point |
| `./mvnw test` | Lance les tests (base H2 en mémoire, profil `test`) et génère le rapport de couverture `target/site/jacoco/index.html` |
| `./mvnw verify` | Idem, et échoue si la couverture des lignes ou des branches est inférieure à 70 % |
| `./mvnw spring-boot:test-run` | Lance l'API pour les tests end-to-end (profil `e2e` toujours actif), sur une base H2 en mémoire vide à chaque démarrage (voir [Tests end-to-end](#tests-end-to-end-cypress)) |

### Données de démonstration (profil `dev` uniquement)

Lancée avec le profil `dev`, l'API ajoute au premier démarrage deux comptes, leurs abonnements, trois articles et deux commentaires (rien n'est ajouté si les comptes existent déjà). Ces comptes ont un mot de passe connu : **ne jamais utiliser le profil `dev` en conditions réelles**.

| Nom d'utilisateur | E-mail | Mot de passe | Thèmes suivis |
|-------------------|--------|--------------|---------------|
| `user1` | `user1@example.com` | `Demo1234!` | Java, Angular |
| `user2` | `user2@example.com` | `Demo1234!` | Java, Spring |

### Documentation de l'API

La documentation interactive (Swagger UI) est générée à partir du code par springdoc-openapi. API lancée, elle est disponible sur **<http://localhost:8080/swagger-ui.html>** (spécification OpenAPI brute : <http://localhost:8080/v3/api-docs>). Chaque route y est décrite, avec ses codes de réponse et le format des données.

Pour essayer une route protégée dans Swagger UI :

1. Appeler `POST /api/auth/register` (ou `POST /api/auth/login`) avec « Try it out », puis copier le `token` de la réponse.
2. Cliquer sur **Authorize** et coller le token (sans le mot `Bearer`).
3. Les routes protégées 🔒 s'appellent alors avec ce token.

Toutes les routes sont préfixées par `/api`. 🔒 = token JWT obligatoire (en-tête `Authorization: Bearer <token>`) ; l'utilisateur concerné est toujours déduit du token, jamais de l'URL.

| Méthode | Route | Rôle | Corps envoyé | Réponse | Erreurs |
|---------|-------|------|--------------|---------|---------|
| POST | `/auth/register` | Créer un compte ; l'utilisateur est connecté directement | `{ username, email, password }` | `201` `{ token }` | `400`, `409` e-mail ou nom déjà utilisé |
| POST | `/auth/login` | Se connecter par e-mail **ou** nom d'utilisateur | `{ identifier, password }` | `200` `{ token }` | `400`, `401` identifiants incorrects |
| GET | `/users/me` 🔒 | Consulter son profil | — | `200` `{ id, username, email }` | `401` |
| PUT | `/users/me` 🔒 | Modifier son profil (mot de passe vide = inchangé) | `{ username, email, password }` | `200` `{ id, username, email }` | `400`, `401`, `409` |
| GET | `/topics` 🔒 | Lister tous les thèmes, avec l'état d'abonnement | — | `200` `[{ id, name, description, subscribed }]` | `401` |
| POST | `/users/me/subscriptions/{topicId}` 🔒 | S'abonner à un thème (sans effet si déjà abonné) | — | `204` | `401`, `404` thème |
| DELETE | `/users/me/subscriptions/{topicId}` 🔒 | Se désabonner d'un thème | — | `204` | `401`, `404` thème |
| GET | `/posts` 🔒 | Fil d'actualité : articles des thèmes suivis, du plus récent au plus ancien | — | `200` `[{ id, title, content, createdAt, authorUsername, topicId, topicName }]` | `401` |
| POST | `/posts` 🔒 | Publier un article (auteur et date fixés par le serveur) | `{ topicId, title, content }` | `201` article créé | `400`, `401`, `404` thème |
| GET | `/posts/{id}` 🔒 | Consulter un article | — | `200` article | `401`, `404` article |
| GET | `/posts/{postId}/comments` 🔒 | Lister les commentaires d'un article, du plus ancien au plus récent | — | `200` `[{ id, content, createdAt, authorUsername }]` | `401`, `404` article |
| POST | `/posts/{postId}/comments` 🔒 | Commenter un article (auteur et date fixés par le serveur) | `{ content }` | `201` commentaire créé | `400`, `401`, `404` article |

**Format des erreurs** : `400`, `404` et `409` (ainsi que le `401` de la connexion) renvoient un objet `ProblemDetail` (RFC 9457) avec un message en français ; une erreur de validation (`400`) liste les champs en cause dans `errors`. Un `401` dû au token (absent, invalide ou expiré) a un corps vide.

## Front

Application Angular 22 (Angular CLI 22.2.6, styles en SCSS), dans le dossier `front/`.

Installer les dépendances avant le premier lancement : `npm install`.

### Configuration

L'URL de l'API est définie dans `src/environments/environment.development.ts` (utilisé par `ng serve`) et `src/environments/environment.ts` (utilisé par `ng build`). Par défaut : `http://localhost:8080/api`.

### Commandes (depuis `front/`)

| Commande | Rôle |
|----------|------|
| `npm start` | Lance l'application sur `http://localhost:4200` |
| `npm test` | Lance les tests unitaires (Vitest) |
| `npx ng test --watch=false --coverage` | Lance les tests une fois, génère le rapport de couverture `coverage/` et échoue si la couverture est inférieure à 70 % |
| `npm run lint` | Analyse le code avec ESLint (TypeScript, Angular, accessibilité des templates) |
| `npm run format:check` | Vérifie que le code respecte le formatage Prettier |
| `npm run build` | Compile l'application dans `dist/` |
| `npm run cypress:run` | Lance les tests end-to-end Cypress dans Chrome, sans interface (voir ci-dessous) |
| `npm run cypress:open` | Ouvre l'interface de Cypress pour lancer et suivre les tests pas à pas |

### Tests end-to-end (Cypress)

Les tests end-to-end pilotent un vrai navigateur (Chrome) sur l'application complète : front → API → base de données. Ils sont dans `front/cypress/e2e/` :

| Fichier | Ce qu'il vérifie |
|---------|------------------|
| `home.cy.ts` | La page d'accueil s'affiche et mène à l'inscription (n'a besoin que du front) |
| `auth.cy.ts` | Inscription, connexion par e-mail et par nom d'utilisateur, mauvais mot de passe, session gardée après rechargement, déconnexion |
| `topics.cy.ts` | Abonnement à un thème |
| `posts.cy.ts` | Création d'un article, fil d'actualité, tri du fil |
| `comments.cy.ts` | Commentaire sur un article |
| `profile.cy.ts` | Modification du profil, désabonnement |

Chaque test est indépendant : il crée son propre compte. Les commandes de `cypress/support/commands.ts` (`cy.connecterUtilisateur()`, `cy.abonnerA()`, `cy.creerArticle()`…) préparent ces données en appelant directement l'API, sans repasser par les formulaires.

Les tests créent de vrais comptes et articles. Ils utilisent donc une **API de test**, sur une base H2 en mémoire vide à chaque démarrage (seuls les thèmes sont insérés) : la base MySQL n'est jamais touchée. Chaque lancement crée des données uniques : on peut relancer les tests sans redémarrer l'API.

1. **Arrêter l'API normale** si elle tourne (le port 8080 doit être libre).
2. Lancer l'API de test, depuis `back/` : `./mvnw spring-boot:test-run` (sous PowerShell : `.\mvnw.cmd spring-boot:test-run`). Le profil `e2e` est activé automatiquement.
3. **Vérifier dans le log de l'API de test** la ligne `Database JDBC URL [jdbc:h2:mem:mdd-e2e]` (et « Thèmes de référence : 8 ajouté(s) »). Si l'API s'arrête avec « Port 8080 was already in use », l'API normale tourne encore : l'arrêter. Garde-fou : avant d'écrire quoi que ce soit, Cypress vérifie que l'API qui répond est bien l'API de test (en-tête `X-MDD-Profile: e2e`) ; sinon tous les tests s'arrêtent avec le message « L'API sur le port 8080 n'est pas l'API de test ».
4. Lancer le front, depuis `front/` : `npm start`.
5. Lancer les tests, depuis `front/` : `npm run cypress:run` (ou `npm run cypress:open` pour les suivre pas à pas).

⚠️ Utiliser `spring-boot:test-run` et non `spring-boot:run` : ce dernier ne voit pas la configuration de test et se connecterait à la base MySQL.

## Déploiement

Le MVP est prévu pour un déploiement interne. Pour le construire et le lancer hors de l'environnement de développement :

1. **Base de données** : créer la base et le compte avec `back/sql/init-database.sql` (voir [Base de données](#base-de-données)) ; Hibernate crée les tables au premier démarrage.
2. **API** : depuis `back/`, `./mvnw clean package` produit `target/mdd-api-1.0.0.jar` (les tests sont lancés pendant la construction). Le lancer avec `java -jar mdd-api-1.0.0.jar` (Java 21), les variables de la [configuration](#configuration) étant définies dans l'environnement du serveur (`CORS_ALLOWED_ORIGIN` = adresse publique du front). Ne pas activer le profil `dev`.
3. **Front** : renseigner l'adresse publique de l'API dans `front/src/environments/environment.ts` (`apiUrl`), puis `npm run build` depuis `front/`. Les fichiers à publier sont dans `front/dist/front/browser/` : les servir avec un serveur web (Nginx, Apache…) qui renvoie `index.html` pour toute adresse inconnue, afin que les routes d'Angular (`/posts`, `/topics`…) fonctionnent au rechargement.
4. **Avant une ouverture au public** : voir les recommandations de la [revue technique](JUSTIFICATION_CHOIX_TECHNIQUES.md#recommandations) (HTTPS, limite des tentatives de connexion, en-tête CSP, Swagger réservé au profil `dev`) et la [conformité](JUSTIFICATION_CHOIX_TECHNIQUES.md#34-conformité-et-données-personnelles) (coordonnées de l'éditeur et de l'hébergeur à compléter dans les mentions légales).
