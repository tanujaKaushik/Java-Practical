import java.util.logging.*;

class CoffeeMachine {
    private static final Logger logger = Logger.getLogger(CoffeeMachine.class.getName());
    private boolean hasBeans;
    private boolean hasWater;

    CoffeeMachine(boolean hasBeans, boolean hasWater) {
        this.hasBeans = hasBeans;
        this.hasWater = hasWater;
    }

    void brew() {
        logger.info("Starting brew process...");
        try {
            if (!hasBeans) throw new Exception("No coffee beans!");
            if (!hasWater) throw new Exception("No water!");
            System.out.println("✅ Brewing your coffee...");
            logger.info("Coffee brewed successfully.");
        } catch (Exception e) {
            logger.severe("Brew failed: " + e.getMessage());
        } finally {
            logger.info("Brew process ended.\n");
        }
    }
}

public class Q12 {
// public class CoffeeApp {
    public static void main(String[] args) {
        CoffeeMachine machine1 = new CoffeeMachine(true, true);
        CoffeeMachine machine2 = new CoffeeMachine(false, true);
        CoffeeMachine machine3 = new CoffeeMachine(true, false);

        machine1.brew(); // success
        machine2.brew(); // missing beans
        machine3.brew(); // missing water
    }
}
