# CSE482 — Automated Software Testing Lab Final Project

This repository organizes all three parts of the Automated Software Testing (CSE482) lab project into clean, self-contained directories.

## Repository Structure

```text
AST_LAB_Final/
├── part-a-cucumber/     # Part A: BDD with Cucumber 7, JUnit 5, Maven & PicoContainer
├── part-b-cypress/      # Part B: E2E Testing with Cypress (Task 1 + Task 2)
├── part-c-dvwa/         # Part C: DVWA SQL Injection (Conceptual answers + local lab template)
├── CHECKLIST.md         # Requirement-by-requirement cross-verification against the project PDF
└── README.md            # This overview
```

## Quick Start

### Part A — Cucumber BDD
```bash
cd part-a-cucumber
mvn test
mvn test -Dcucumber.filter.tags="@smoke"
mvn test -Dcucumber.filter.tags="not @negative"
```
See [part-a-cucumber/README.md](part-a-cucumber/README.md) for full details.

### Part B — Cypress E2E
```bash
cd part-b-cypress
npm install
npm run cy:run
```
See [part-b-cypress/README.md](part-b-cypress/README.md) for full details.

### Part C — DVWA (Local Lab Only)
See [part-c-dvwa/README.md](part-c-dvwa/README.md) for local Docker setup, conceptual answers to all 6 questions, and the observation template to complete in your local DVWA instance.
