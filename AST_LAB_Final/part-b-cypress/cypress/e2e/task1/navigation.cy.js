/// <reference types="cypress" />

describe("Task 1 — Navigation Tests (SauceDemo)", () => {
  it("Navigation Test 1: Click on a menu/navigation link and assert URL and heading", () => {
    cy.visit("/");
    cy.get('[data-test="username"]').type("standard_user");
    cy.get('[data-test="password"]').type("secret_sauce");
    cy.get('[data-test="login-button"]').click();

    // Open cart via navigation link in header
    cy.get('[data-test="shopping-cart-link"]').click();

    cy.url().should("include", "/cart.html");
    cy.get('[data-test="title"]').should("be.visible").and("have.text", "Your Cart");
  });

  it("Navigation Test 2: Visit 2 different pages in sequence and assert each heading", () => {
    cy.visit("/");
    cy.get('[data-test="username"]').type("standard_user");
    cy.get('[data-test="password"]').type("secret_sauce");
    cy.get('[data-test="login-button"]').click();

    // Page 1: Products (Inventory)
    cy.url().should("include", "/inventory.html");
    cy.get('[data-test="title"]').should("have.text", "Products");

    // Navigate to a product details page
    cy.get('[data-test="inventory-item-name"]').first().click();
    cy.url().should("include", "/inventory-item.html");
    cy.get('[data-test="inventory-item-name"]').should("be.visible");

    // Page 2: Cart page
    cy.get('[data-test="shopping-cart-link"]').click();
    cy.url().should("include", "/cart.html");
    cy.get('[data-test="title"]').should("have.text", "Your Cart");
  });
});
