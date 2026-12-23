package shop.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Step definitions for pricing, discounts, shipping, totals, and expected error assertions.
 */
public class CheckoutSteps {

    private final CartWorld world;

    public CheckoutSteps(CartWorld world) {
        this.world = world;
    }

    @When("the customer applies discount code {string}")
    public void theCustomerAppliesDiscountCode(String code) {
        world.clearException();
        if ("NONE".equalsIgnoreCase(code.trim())) {
            return;
        }
        try {
            world.getCart().applyDiscountCode(code);
        } catch (Exception e) {
            world.setLastException(e);
        }
    }

    @When("the customer adds items worth {double} using {int} Headphones, {int} Backpack, {int} Notebook, and {int} Pen")
    public void theCustomerAddsCombinationOfItems(
            double targetAmount, int headphones, int backpack, int notebook, int pen) {
        world.clearException();
        try {
            if (headphones > 0) world.getCart().addItem("Headphones", headphones);
            if (backpack > 0) world.getCart().addItem("Backpack", backpack);
            if (notebook > 0) world.getCart().addItem("Notebook", notebook);
            if (pen > 0) world.getCart().addItem("Pen", pen);
        } catch (Exception e) {
            world.setLastException(e);
        }
        assertEquals(targetAmount, world.getCart().getSubtotal(), 0.001,
                "Constructed cart subtotal should match target amount");
    }

    @Then("the subtotal should be {money}")
    public void theSubtotalShouldBe(Double expectedSubtotal) {
        assertEquals(expectedSubtotal, world.getCart().getSubtotal(), 0.001);
    }

    @Then("the shipping cost should be {money}")
    public void theShippingCostShouldBe(Double expectedShipping) {
        assertEquals(expectedShipping, world.getCart().getShipping(), 0.001);
    }

    @Then("the cart total should be {money}")
    public void theCartTotalShouldBe(Double expectedTotal) {
        assertEquals(expectedTotal, world.getCart().getTotal(), 0.001);
    }

    @Then("the numeric total should be {double}")
    public void theNumericTotalShouldBe(double expectedTotal) {
        assertEquals(expectedTotal, world.getCart().getTotal(), 0.001);
    }

    @Then("an error message {string} should be shown")
    public void anErrorMessageShouldBeShown(String expectedMessage) {
        assertNotNull(world.getLastException(),
                "Expected an error with message '" + expectedMessage + "', but no exception was thrown");
        assertEquals(expectedMessage, world.getLastException().getMessage());
    }

    @Then("the checkout outcome should be total {money} and error {string}")
    public void theCheckoutOutcomeShouldBe(Double expectedTotal, String expectedError) {
        if ("NONE".equalsIgnoreCase(expectedError.trim())) {
            assertNull(world.getLastException(),
                    "Expected no error, but got: " + (world.getLastException() != null ? world.getLastException().getMessage() : ""));
            assertEquals(expectedTotal, world.getCart().getTotal(), 0.001);
        } else {
            assertNotNull(world.getLastException(),
                    "Expected error '" + expectedError + "' but no exception was thrown");
            assertEquals(expectedError, world.getLastException().getMessage());
        }
    }
}
