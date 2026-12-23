# Part B — Cypress End-to-End (E2E) Testing

Automated UI and E2E test suite built with Cypress against [SauceDemo](https://www.saucedemo.com).

## Project Structure

```text
part-b-cypress/
├── cypress/
│   ├── e2e/
│   │   ├── task1/
│   │   │   ├── login.cy.js         # Login Tests 1, 2, 3
│   │   │   ├── navigation.cy.js    # Navigation Tests 1 & 2
│   │   │   ├── form.cy.js          # Checkout Form Test 1
│   │   │   └── bonus.cy.js         # Extra Practice (dropdown, cy.contains, screenshot, logout)
│   │   └── task2/
│   │       └── advanced.cy.js      # Assertions, Negative Assertion, Alias, Custom Command, beforeEach
│   └── support/
│       ├── commands.js             # Custom cy.login() command
│       └── e2e.js
├── cypress.config.js
├── package.json
└── README.md
```

## Prerequisites

- **Node.js 18+** (`node -v`)
- **npm** (`npm -v`)

## Installation

```bash
cd part-b-cypress
npm install
```

## How to Run Tests

### Run all tests headlessly (terminal)
```bash
npm run cy:run
```

### Run Task 1 tests only
```bash
npm run test:task1
```

### Run Task 2 tests only
```bash
npm run test:task2
```

### Open interactive Cypress Test Runner (browser)
```bash
npm run cy:open
```

## What Task 1 Covers
- **Login Tests (1–3)**: Valid login reaching `/inventory.html`, invalid password error handling, and empty field validation.
- **Navigation Tests (1–2)**: Clicking navigation links to verify URL/heading and visiting multiple pages in sequence.
- **Form Test 1**: Completing the SauceDemo checkout form (First Name, Last Name, Postal Code) and verifying the order confirmation message.
- **Extra Practice (Bonus)**: Element visibility with `cy.contains()`, sorting dropdown verification, `cy.screenshot()`, and logout flow.

## What Task 2 Covers
- **Assertion Practice**: Three separate assertions using `should('be.visible')`, `should('have.text', '...')`, and `should('have.attr', '...')`.
- **Negative Assertion**: Verifying the error banner and empty cart badge do not exist (`should('not.exist')`).
- **Alias Practice**: Storing an element with `.as('usernameInput')` and reusing it via `cy.get('@usernameInput')`.
- **Custom Command**: Reusable `cy.login(username, password)` defined in `cypress/support/commands.js`.
- **`beforeEach` Hook**: Running `cy.visit('/')` automatically before each test in `advanced.cy.js`.

## Reflection: Challenge Faced and How It Was Solved

One difficulty I encountered during Task 2 was keeping selectors clean and resilient when testing multiple interactions on the same page without duplicating login and navigation logic across every test. Initially, repeating `cy.visit()` and typing credentials inside each `it()` block made the spec files verbose and harder to maintain whenever a selector or flow changed. I also noticed that chaining assertions directly on elements that re-render or update state can become confusing if selectors are not consistent. To solve this, I moved the repeated page load into a `beforeEach()` hook, standardized on SauceDemo's `data-test` attributes, and extracted the authentication flow into a reusable `cy.login()` custom command in `cypress/support/commands.js`. This made the Task 2 tests much shorter, easier to read, and far more reliable across runs.
