package shop.steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.nio.charset.StandardCharsets;

/**
 * Cucumber lifecycle hooks using shared CartWorld state.
 */
public class Hooks {

    private final CartWorld world;

    public Hooks(CartWorld world) {
        this.world = world;
    }

    @Before
    public void setUp() {
        world.reset();
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            String details = "Step failed in scenario: " + scenario.getName()
                    + "\nCart items: " + world.getCart().getItems()
                    + "\nLast exception: " + (world.getLastException() != null
                    ? world.getLastException().getMessage()
                    : "none");
            System.err.println(details);
            scenario.attach(details.getBytes(StandardCharsets.UTF_8), "text/plain", "Failure Details");
        }
    }

    @After
    public void tearDown() {
        if (world.getCart() != null) {
            world.getCart().clear();
        }
        world.clearException();
    }
}
