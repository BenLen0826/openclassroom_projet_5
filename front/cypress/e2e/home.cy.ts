// Test de fumée : l'application démarre et la page d'accueil mène à l'inscription.
// Il ne demande pas l'API : seul le front (npm start) doit tourner.
//
// Rappel des bases de Cypress :
// - cy.visit('/')            ouvre une page (baseUrl de cypress.config.ts + '/') ;
// - cy.get(sélecteur CSS)     cherche un élément ; cy.contains('a', 'texte') cherche une balise par son texte ;
// - .should(...)              vérifie, en réessayant jusqu'à 4 s (pas besoin d'attendre soi-même) ;
// - .click(), .type('texte')  agissent comme l'utilisateur.
describe("Page d'accueil", () => {
  it("propose de se connecter et de s'inscrire", () => {
    cy.visit('/');

    cy.get('img[alt="Logo MDD"]').should('be.visible');
    cy.contains('a', 'Se connecter').should('be.visible');
    cy.contains('a', "S'inscrire").click();

    cy.url().should('include', '/register');
  });
});

describe('Pages légales', () => {
  it('sont accessibles sans connexion depuis le pied de page', () => {
    cy.visit('/');

    cy.contains('footer a', 'Politique de confidentialité').click();
    cy.url().should('include', '/privacy-policy');
    cy.contains('h1', 'Politique de confidentialité').should('be.visible');

    cy.contains('footer a', 'Mentions légales').click();
    cy.contains('h1', 'Mentions légales').should('be.visible');

    cy.get('a[aria-label="Retour"]').click();
    cy.contains('a', 'Se connecter').should('be.visible');
  });
});
