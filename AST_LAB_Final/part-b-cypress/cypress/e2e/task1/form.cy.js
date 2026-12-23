/// <reference types="cypress" />

describe("Task 1 — Form Submission Test (SauceDemo Checkout)", () => {
  it("Form Test 1: Fill out the checkout form, submit it, and assert confirmation", () => {
    cy.visit("/");
    cy.get('[data-test="username"]').type("standard_user");
    cy.get('[data-test="password"]').type("secret_sauce");
    cy.get('[data-test="login-button"]').click();

    // Add one item and proceed to checkout form
    cy.get('[data-test="add-to-cart-sauce-labs-backpack"]').click();
    cy.get('[data-test="shopping-cart-link"]').click();
    cy.get('[data-test="checkout"]').click();

    // Fill out Checkout: Your Information form
    cy.url().should("include", "/checkout-step-one.html");
    cy.get('[data-test="firstName"]').type("Ali");
    cy.get('[data-test="lastName"]').type("Khan");
    cy.get('[data-test="postalCode"]').type("54000");
    cy.get('[data-test="continue"]').click();

    // Assert Checkout Overview page and finish order
    cy.url().should("include", "/checkout-step-two.html");
    cy.get('[data-test="title"]').should("have.text", "Checkout: Overview");
    cy.get('[data-test="finish"]').click();

    // Assert confirmation message
    cy.url().should("include", "/checkout-complete.html");
    cy.get('[data-test="complete-header"]')
      .should("be.visible")
      .and("have.text", "Thank you for your order!");
  });
});
