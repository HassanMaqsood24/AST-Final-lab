// ***********************************************
// Custom Cypress Commands (Part B - Task 2)
// ***********************************************

/**
 * Custom command to log in to SauceDemo.
 * Usage: cy.login('standard_user', 'secret_sauce')
 */
Cypress.Commands.add("login", (username, password) => {
  cy.get('[data-test="username"]').clear().type(username);
  cy.get('[data-test="password"]').clear().type(password);
  cy.get('[data-test="login-button"]').click();
});
