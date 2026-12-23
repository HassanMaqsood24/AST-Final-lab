/// <reference types="cypress" />

describe("Task 1 — Extra Practice (Bonus Tasks)", () => {
  it("Checks visibility, selects a sort dropdown option, uses cy.contains(), takes a screenshot, and logs out", () => {
    cy.visit("/");
    cy.get('[data-test="username"]').type("standard_user");
    cy.get('[data-test="password"]').type("secret_sauce");
    cy.get('[data-test="login-button"]').click();

    // Check specific text/element visibility using cy.contains()
    cy.contains("Swag Labs").should("be.visible");

    // Select an option from the sort dropdown (Price: low to high)
    cy.get('[data-test="product-sort-container"]').select("lohi");
    cy.get('[data-test="inventory-item-price"]').first().should("have.text", "$7.99");

    // Capture a screenshot during execution
    cy.screenshot("sorted-products-page");

    // Log out and assert login page is shown again
    cy.get("#react-burger-menu-btn").click();
    cy.get('[data-test="logout-sidebar-link"]').should("be.visible").click();
    cy.get('[data-test="login-button"]').should("be.visible");
  });
});
