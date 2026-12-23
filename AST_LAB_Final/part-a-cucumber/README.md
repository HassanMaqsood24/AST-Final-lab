# Part A — Shopping Cart BDD (Cucumber 7 + JUnit 5 + Maven)

Behaviour Driven Development test suite for `shop.Cart` using Java 17+, Maven, Cucumber 7, PicoContainer, and JUnit 5.

## Project Structure

```text
part-a-cucumber/
├── pom.xml
├── reports/
│   └── cucumber-report.html            # Generated HTML report (commit after running mvn test)
├── src/
│   ├── main/java/shop/
│   │   └── Cart.java                   # System Under Test (business logic only)
│   └── test/
│       ├── java/shop/
│       │   ├── RunCucumberTest.java    # JUnit 5 @Suite runner
│       │   └── steps/
│       │       ├── CartWorld.java      # Shared state injected via PicoContainer
│       │       ├── Hooks.java          # @Before, @After, @AfterStep hooks
│       │       ├── ParameterTypes.java # Custom @ParameterType {money}
│       │       ├── CartSteps.java      # Cart management & DataTable steps
│       │       └── CheckoutSteps.java  # Pricing, discounts, shipping & error steps
│       └── resources/
│           ├── junit-platform.properties
│           └── features/
│               └── cart.feature        # Gherkin specifications (Task 1 + Task 2 + Rule bonus)
└── README.md
```

## Prerequisites

- **Java 17+** (`java -version`)
- **Apache Maven 3.8+** (`mvn -version`)

## Setup & Run Commands

Navigate into `part-a-cucumber/`:

```bash
cd part-a-cucumber
```

### Run all scenarios

```bash
mvn test
```

### Run by tag (Task 2E)

Run only `@smoke` scenarios:
```bash
mvn test -Dcucumber.filter.tags="@smoke"
```

Run only `@regression` scenarios:
```bash
mvn test -Dcucumber.filter.tags="@regression"
```

Run only `@negative` scenarios:
```bash
mvn test -Dcucumber.filter.tags="@negative"
```

Exclude a tag (e.g., run everything except `@negative`):
```bash
mvn test -Dcucumber.filter.tags="not @negative"
```

## Reports (Task 2F)

Configured in `src/test/resources/junit-platform.properties`:
- **HTML Report**: `reports/cucumber-report.html`
- **JSON Report**: `target/cucumber-reports/cucumber.json`

After running `mvn test`, open `reports/cucumber-report.html` in your browser and commit it to the repository.

## Capturing Required Screenshots

1. **Undefined-step snippets (Task 1C)**: Before running with full step definitions (or by temporarily adding one unimplemented step in a scenario), run `mvn test` and screenshot the undefined-step snippets printed by Cucumber.
2. **All scenarios passing**: Run `mvn test` and screenshot the terminal output showing 0 failures.
3. **Tag run**: Run `mvn test -Dcucumber.filter.tags="@smoke"` (or `"not @negative"`) and screenshot the output.
