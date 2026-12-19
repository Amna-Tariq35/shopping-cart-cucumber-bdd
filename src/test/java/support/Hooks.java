
package support;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    private final World world;

    public Hooks(World world) {
        this.world = world;
    }

    @Before
    public void setUp() {
        world.cart = new shop.Cart();
        world.caughtException = null;
    }

    @After
    public void tearDown() {
        if (world.cart != null) {
            world.cart.clearCart();
        }

        world.caughtException = null;
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            scenario.log("Step failed. Please check the test output.");
        }
    }
}
