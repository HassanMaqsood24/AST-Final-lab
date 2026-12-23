# Cross-Verification Checklist (Against Project PDF)

This checklist maps every requirement from the CSE482 Lab Final Project document to the exact files in this workspace and lists the manual steps you need to complete before submission.

---

## Part A — Cucumber BDD (`part-a-cucumber/`)

### System Under Test (`shop.Cart`)
- [x] `src/main/java/shop/Cart.java` created (no Spring, DB, or browser)
- [x] Catalogue: Pen (\$2), Notebook (\$5), Backpack (\$40), Headphones (\$60)
- [x] Max 10 of any one item enforced (throws exception if exceeded)
- [x] Quantity < 1 throws `"Quantity must be at least 1"`
- [x] Adding existing item increases quantity
- [x] Discount codes: `SAVE10` (10% off any subtotal), `SAVE20` (20% off when subtotal >= \$100), any other throws `"Invalid code"`
- [x] Shipping: \$5, free when discounted subtotal >= \$50 (and \$0 for empty cart)
- [x] Verified `Cart.java` compiles cleanly with `--release 17`

### Task 1: Gherkin and Cucumber Basics
- [x] **1A. Setup**: `pom.xml` includes `cucumber-java`, `cucumber-junit-platform-engine`, `junit-platform-suite`, `junit-jupiter` (and `cucumber-picocontainer`). `RunCucumberTest.java` has `@Suite`, `@IncludeEngines("cucumber")`, `@SelectClasspathResource("features")`. `README.md` includes setup and run commands.
- [x] **1B. Feature File**: `src/test/resources/features/cart.feature` has `Feature` description, uses `Given`, `When`, `Then`, `And`, `But`, and covers all 6+ required scenarios (add one item, add same item twice, remove item, empty cart \$0, mixed items subtotal, shipping charged, shipping free).
- [x] **1C. Step Definitions**: Implemented in `CartSteps.java` and `CheckoutSteps.java` using `{string}`, `{int}`, `{double}`, and `{money}`, reusing 11 distinct steps across scenarios (requirement: >= 8).
- [ ] **1C. Manual Action**: Run `mvn test` before/with an undefined step to capture the **undefined-step snippets screenshot**.
- [x] **1D. Implementation**: Business logic lives exclusively in `Cart.java`.
- [x] **1E. Negative Scenarios**: 3+ negative scenarios included (quantity 0, adding 11th unit, removed item absent from cart, plus invalid discount code).

### Task 2: Intermediate Cucumber
- [x] **2A. Background & Scenario Outline**: `Background` creates an empty cart; `Scenario Outline` has 7 `Examples` rows covering `SAVE10`, `SAVE20` at \$99 and \$100, invalid code, and the \$50 shipping boundary (\$49 vs \$50).
- [x] **2B. Data Table**: `"the customer adds these items"` takes `io.cucumber.datatable.DataTable` with `item` and `quantity` columns and reads it via `asMaps()`.
- [x] **2C. Custom Parameter Type**: `@ParameterType` `{money}` in `ParameterTypes.java` used in 4 steps (`subtotal`, `shipping`, `total`, `checkout outcome`).
- [x] **2D. Hooks**: `Hooks.java` implements `@Before` (fresh cart), `@After` (clean up), and `@AfterStep` (prints & attaches failure details via `Scenario` when failed).
- [x] **2E. Tags & Configuration**: Scenarios tagged `@smoke`, `@regression`, `@negative`; defaults in `src/test/resources/junit-platform.properties`; tag run & exclusion Maven commands documented in `part-a-cucumber/README.md`.
- [x] **2F. Reporting**: `cucumber.plugin` configured for HTML (`reports/cucumber-report.html`) and JSON (`target/cucumber-reports/cucumber.json`).
- [x] **2G. Shared State & Expected Errors**: `cucumber-picocontainer` injects `CartWorld` into `Hooks`, `CartSteps`, and `CheckoutSteps`; exceptions caught in `@When` and exact messages verified in `@Then` for all 3 error rules.
- [x] **Bonus**: Uses the Gherkin `Rule:` keyword to group scenarios cleanly.

### Part A — Manual Submission Actions
- [ ] Install Maven (and ensure JDK 17+ is on `PATH` — JDK 25 is already at `/Library/Java/JavaVirtualMachines/jdk-25.jdk/Contents/Home`).
- [ ] Run `mvn test` inside `part-a-cucumber/` so `reports/cucumber-report.html` is generated.
- [ ] Take 3 screenshots:
  1. Undefined-step snippets (Task 1C)
  2. All scenarios passing (`mvn test`)
  3. One tag run (e.g., `mvn test -Dcucumber.filter.tags="@smoke"` or `"not @negative"`)
- [ ] Commit `reports/cucumber-report.html` and screenshots to your GitHub repo.

---

## Part B — Cypress E2E Testing (`part-b-cypress/`)

### Task 1: UI Test Suite (`cypress/e2e/task1/`)
- [x] Separate spec files inside `cypress/e2e/task1/`: `login.cy.js`, `navigation.cy.js`, `form.cy.js`, `bonus.cy.js`
- [x] **Login Test 1**: Valid credentials -> lands on `/inventory.html` (`Products`)
- [x] **Login Test 2**: Incorrect password -> error message displayed
- [x] **Login Test 3**: Both fields empty -> validation message displayed
- [x] **Navigation Test 1**: Click menu/cart link -> asserts URL & heading
- [x] **Navigation Test 2**: Visit multiple pages in sequence -> asserts headings
- [x] **Form Test 1**: Fill & submit checkout form -> asserts order confirmation
- [x] Every test uses `cy.visit()`, `cy.get()`, and `cy.should()`
- [x] **Extra Practice (Bonus)**: `bonus.cy.js` covers visibility, dropdown sort, `cy.contains()`, `cy.screenshot()`, and logout

### Task 2: Assertions, Aliases & Custom Commands (`cypress/e2e/task2/`)
- [x] Separate spec file: `cypress/e2e/task2/advanced.cy.js`
- [x] **Assertion Practice**: 3 tests using `be.visible`, `have.text`, and `have.attr` — each targeting a **different** element (`login-button`, `.login_logo`, `username` input)
- [x] **Negative Assertion**: Uses `should('not.exist')`
- [x] **Alias Practice**: Uses `.as('usernameInput')` and `cy.get('@usernameInput')`
- [x] **Custom Command**: `cy.login(username, password)` in `cypress/support/commands.js`
- [x] **`beforeEach` Hook**: Runs `cy.visit('/')` before every test in `advanced.cy.js`
- [x] **README**: Explains Task 1, Task 2, how to run tests, and includes the required 4–6 sentence reflection paragraph

### Part B — Manual Submission Actions
- [ ] Run `cd part-b-cypress && npm install`
- [ ] Run `npm run cy:run` (or `npm run cy:open`)
- [ ] Take at least one screenshot of all tests passing in the terminal or Cypress Test Runner.

---

## Part C — DVWA Penetration Testing (`part-c-dvwa/`)

- [x] **Conceptual Answers**: All 6 theoretical questions answered thoroughly in `part-c-dvwa/README.md`
- [x] **Local Lab Setup & Template**: Docker launch command and structured 8-stage observation table provided
- [ ] **Manual Action**: Run DVWA locally in Docker (`docker run --rm -it -p 8080:80 vulnerables/web-dvwa`), set security to **High**, and complete Stages 1–8 hands-on in your local lab, recording your queries, outputs, and screenshots in `part-c-dvwa/README.md`.
