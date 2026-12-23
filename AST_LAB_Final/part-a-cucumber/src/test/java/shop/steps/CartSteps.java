package shop.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Step definitions for cart item management (adding, removing, checking quantities).
 */
public class CartSteps {

    private final CartWorld world;

    public CartSteps(CartWorld world) {
        this.world = world;
    }

    @Given("the customer has an empty cart")
    public void theCustomerHasAnEmptyCart() {
        world.reset();
    }

    @When("the customer adds {int} {string} to the cart")
    public void theCustomerAddsItemToTheCart(int quantity, String item) {
        world.clearException();
        try {
            world.getCart().addItem(item, quantity);
        } catch (Exception e) {
            world.setLastException(e);
        }
    }

    @When("the customer adds these items")
    public void theCustomerAddsTheseItems(DataTable dataTable) {
        world.clearException();
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        try {
            for (Map<String, String> row : rows) {
                String item = row.get("item").trim();
                int quantity = Integer.parseInt(row.get("quantity").trim());
                world.getCart().addItem(item, quantity);
            }
        } catch (Exception e) {
            world.setLastException(e);
        }
    }

    @When("the customer removes {string} from the cart")
    public void theCustomerRemovesItemFromTheCart(String item) {
        world.clearException();
        world.getCart().removeItem(item);
    }

    @Then("the cart should contain {int} of {string}")
    public void theCartShouldContainQuantityOfItem(int expectedQuantity, String item) {
        assertEquals(expectedQuantity, world.getCart().getItemQuantity(item));
    }

    @Then("the cart should not contain {string}")
    public void theCartShouldNotContainItem(String item) {
        assertFalse(world.getCart().containsItem(item),
                "Expected cart not to contain " + item);
    }

    @Then("the cart should be empty")
    public void theCartShouldBeEmpty() {
        assertTrue(world.getCart().isEmpty(), "Expected cart to be empty");
    }
}
