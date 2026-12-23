/// <reference types="cypress" />

describe("Task 2 — Assertions, Aliases, Custom Commands & beforeEach Hook", () => {
  // beforeEach Hook: avoids repeating cy.visit() in every test
  beforeEach(() => {
    cy.visit("/");
  });

  // Assertion Practice 1: should('be.visible') — Element 1: Login button
  it("Assertion Practice 1: Asserts the login button is visible", () => {
    cy.get('[data-test="login-button"]').should("be.visible");
  });

  // Assertion Practice 2: should('have.text', '...') — Element 2: Login logo
  it("Assertion Practice 2: Asserts the login logo has the exact text 'Swag Labs'", () => {
    cy.get(".login_logo").should("have.text", "Swag Labs");
  });

  // Assertion Practice 3: should('have.attr', '...') — Element 3: Username input
  it("Assertion Practice 3: Asserts the username input has placeholder attribute 'Username'", () => {
    cy.get('[data-test="username"]').should("have.attr", "placeholder", "Username");
  });

  // Negative Assertion: should('not.exist')
  it("Negative Assertion: Asserts no error banner exists before login is attempted", () => {
    cy.get('[data-test="error"]').should("not.exist");
  });

  // Alias Practice: cy.get(...).as(...) and cy.get('@...')
  it("Alias Practice: Saves the username input as an alias and interacts with it later", () => {
    cy.get('[data-test="username"]').as("usernameInput");

    cy.get("@usernameInput").type("standard_user");
    cy.get("@usernameInput").should("have.value", "standard_user");
    cy.get("@usernameInput").clear().type("problem_user");
    cy.get("@usernameInput").should("have.value", "problem_user");
  });

  // Custom Command Practice: uses cy.login() from cypress/support/commands.js
  it("Custom Command: Uses cy.login() to sign in and verify the inventory page", () => {
    cy.login("standard_user", "secret_sauce");

    cy.url().should("include", "/inventory.html");
    cy.get('[data-test="title"]').should("have.text", "Products");
    // Negative assertion after login: cart badge does not exist before adding an item
    cy.get('[data-test="shopping-cart-badge"]').should("not.exist");
  });
});
