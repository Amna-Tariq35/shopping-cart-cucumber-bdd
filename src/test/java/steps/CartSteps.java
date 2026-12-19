
package steps;

import io.cucumber.java.ParameterType;
import io.cucumber.java.en.*;
import io.cucumber.datatable.DataTable;
import support.World;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class CartSteps {

    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    @ParameterType("\\$\\d+\\.\\d{2}")
    public Double money(String value) {
        return Double.parseDouble(value.substring(1));
    }

    @Given("the cart is empty")
    public void the_cart_is_empty() {
        world.cart.clearCart();
        world.caughtException = null;
    }

    @Given("the cart contains {int} {string}")
    public void the_cart_contains(Integer quantity, String item) {
        world.cart.addItem(item, quantity);
    }

    @Given("the cart has a subtotal of {money}")
    public void the_cart_has_a_subtotal_of(Double subtotal) {

        if (subtotal == 49.0) {
            world.cart.addItem("Backpack", 1);
            world.cart.addItem("Notebook", 1);
            world.cart.addItem("Pen", 2);

        } else if (subtotal == 50.0) {
            world.cart.addItem("Backpack", 1);
            world.cart.addItem("Pen", 5);

        } else if (subtotal == 99.0) {
            world.cart.addItem("Backpack", 2);
            world.cart.addItem("Notebook", 3);
            world.cart.addItem("Pen", 2);

        } else if (subtotal == 100.0) {
            world.cart.addItem("Backpack", 2);
            world.cart.addItem("Notebook", 4);
        }

        assertEquals(subtotal, world.cart.getSubtotal(), 0.001);
    }

    @When("the customer adds {int} {string} to the cart")
    public void the_customer_adds_to_the_cart(Integer quantity, String item) {
        try {
            world.cart.addItem(item, quantity);
        } catch (IllegalArgumentException e) {
            world.caughtException = e;
        }
    }

    @When("the customer adds these items")
    public void the_customer_adds_these_items(DataTable dataTable) {

        List<Map<String, String>> items = dataTable.asMaps();

        for (Map<String, String> item : items) {
            try {
                world.cart.addItem(
                    item.get("item"),
                    Integer.parseInt(item.get("quantity"))
                );
            } catch (IllegalArgumentException e) {
                world.caughtException = e;
                break;
            }
        }
    }

    @When("the customer removes {string} from the cart")
    public void the_customer_removes_from_the_cart(String item) {
        world.cart.removeItem(item);
    }

    @When("the customer checks the cart total")
    public void the_customer_checks_the_cart_total() {
        // Total is verified in the Then step.
    }

    @When("the customer applies discount code {string}")
    public void the_customer_applies_discount_code(String code) {
        try {
            world.cart.applyDiscount(code);
        } catch (IllegalArgumentException e) {
            world.caughtException = e;
        }
    }

    @Then("the cart should contain {int} {string}")
    public void the_cart_should_contain(Integer quantity, String item) {
        assertEquals(quantity, world.cart.getQuantity(item));
    }

    @Then("the cart should not contain {string}")
    public void the_cart_should_not_contain(String item) {
        assertEquals(0, world.cart.getQuantity(item));
    }

    @Then("the cart total should be {money}")
    public void the_cart_total_should_be(Double expected) {
        assertEquals(expected, world.cart.getTotal(), 0.001);
    }

    @Then("the cart subtotal should be {money}")
    public void the_cart_subtotal_should_be(Double expected) {
        assertEquals(expected, world.cart.getSubtotal(), 0.001);
    }

    @Then("the discounted subtotal should be {money}")
    public void the_discounted_subtotal_should_be(Double expected) {
        assertEquals(expected, world.cart.getDiscountedSubtotal(), 0.001);
    }

    @Then("the shipping cost should be {money}")
    public void the_shipping_cost_should_be(Double expected) {
        assertEquals(expected, world.cart.getShipping(), 0.001);
    }

    @Then("the cart should reject the request with message {string}")
    public void the_cart_should_reject_the_request_with_message(String expectedMessage) {
        assertNotNull(world.caughtException);
        assertEquals(expectedMessage, world.caughtException.getMessage());
    }

    @Then("the discount error should be {string}")
    public void the_discount_error_should_be(String expectedMessage) {

        if (expectedMessage.isEmpty()) {
            assertNull(world.caughtException);
        } else {
            assertNotNull(world.caughtException);
            assertEquals(expectedMessage, world.caughtException.getMessage());
        }
    }
}
