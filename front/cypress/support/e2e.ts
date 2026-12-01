// Chargé automatiquement par Cypress avant chaque fichier de test :
// rend disponibles les commandes personnalisées (cy.connecterUtilisateur, etc.).
import './commands';

// Garde-fou : les tests créent des comptes et des articles. Ils ne doivent tourner que sur l'API
// de test (profil e2e, base H2 en mémoire), reconnue à son en-tête X-MDD-Profile. Si c'est l'API
// normale (base MySQL) qui répond sur le port 8080, on arrête tout avant d'écrire quoi que ce soit.
before(() => {
  cy.request({
    method: 'POST',
    url: `${Cypress.expose('apiUrl')}/auth/login`,
    body: {},
    failOnStatusCode: false,
  }).then((response) => {
    if (response.headers['x-mdd-profile'] !== 'e2e') {
      throw new Error(
        "L'API sur le port 8080 n'est pas l'API de test : arrêtez-la et lancez `./mvnw spring-boot:test-run`.",
      );
    }
  });
});
