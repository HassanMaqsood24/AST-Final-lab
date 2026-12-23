/// <reference types="cypress" />

describe("Task 1 — Login Tests (SauceDemo)", () => {
  it("Login Test 1: Valid username and password lands on the dashboard", () => {
    cy.visit("/");
    cy.get('[data-test="username"]').type("standard_user");
    cy.get('[data-test="password"]').type("secret_sauce");
    cy.get('[data-test="login-button"]').click();

    cy.url().should("include", "/inventory.html");
    cy.get('[data-test="title"]').should("be.visible").and("have.text", "Products");
  });

  it("Login Test 2: Incorrect password displays an error message", () => {
    cy.visit("/");
    cy.get('[data-test="username"]').type("standard_user");
    cy.get('[data-test="password"]').type("wrong_password");
    cy.get('[data-test="login-button"]').click();

    cy.get('[data-test="error"]')
      .should("be.visible")
      .and("contain.text", "Username and password do not match");
  });

  it("Login Test 3: Leaving both fields empty displays a validation message", () => {
    cy.visit("/");
    cy.get('[data-test="login-button"]').click();

    cy.get('[data-test="error"]')
      .should("be.visible")
      .and("have.text", "Epic sadface: Username is required");
  });
});
