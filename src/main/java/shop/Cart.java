
package shop;

import java.util.HashMap;
import java.util.Map;

public class Cart {

    private final Map<String, Integer> items = new HashMap<>();

    private final Map<String, Double> catalogue = Map.of(
        "Pen", 2.0,
        "Notebook", 5.0,
        "Backpack", 40.0,
        "Headphones", 60.0
    );

    private String discountCode;

    public void addItem(String item, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }

        if (!catalogue.containsKey(item)) {
            throw new IllegalArgumentException("Invalid item");
        }

        int currentQuantity = items.getOrDefault(item, 0);

        if (currentQuantity + quantity > 10) {
            throw new IllegalArgumentException("Maximum quantity is 10");
        }

        items.put(item, currentQuantity + quantity);
    }

    public void removeItem(String item) {
        items.remove(item);
    }

    public int getQuantity(String item) {
        return items.getOrDefault(item, 0);
    }

    public double getSubtotal() {
        double subtotal = 0.0;

        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            double price = catalogue.get(entry.getKey());
            subtotal += price * entry.getValue();
        }

        return subtotal;
    }

    public void applyDiscount(String code) {
        if (!"SAVE10".equals(code) && !"SAVE20".equals(code)) {
            throw new IllegalArgumentException("Invalid code");
        }

        discountCode = code;
    }

    public double getDiscountedSubtotal() {
        double subtotal = getSubtotal();

        if ("SAVE10".equals(discountCode)) {
            return subtotal * 0.90;
        }

        if ("SAVE20".equals(discountCode) && subtotal >= 100.0) {
            return subtotal * 0.80;
        }

        return subtotal;
    }

    public double getShipping() {
        if (items.isEmpty()) {
            return 0.0;
        }

        return getDiscountedSubtotal() >= 50.0 ? 0.0 : 5.0;
    }

    public double getTotal() {
        return getDiscountedSubtotal() + getShipping();
    }

    public void clearCart() {
        items.clear();
        discountCode = null;
    }
}
