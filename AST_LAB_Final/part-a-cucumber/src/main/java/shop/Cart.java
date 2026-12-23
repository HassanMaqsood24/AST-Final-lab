package shop;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * System Under Test: Shopping Cart.
 *
 * Catalogue:
 *   Pen        - $2.00
 *   Notebook   - $5.00
 *   Backpack   - $40.00
 *   Headphones - $60.00
 *
 * Rules:
 *   - Maximum 10 of any one item in the cart.
 *   - Quantity must be at least 1 (error: "Quantity must be at least 1").
 *   - Adding an item already in the cart increases its quantity; exceeding 10 throws an error.
 *   - Discount codes:
 *       SAVE10 -> 10% off any subtotal
 *       SAVE20 -> 20% off when subtotal >= $100
 *       Any other code -> error: "Invalid code"
 *   - Shipping: $5.00, free when discounted subtotal >= $50.00 (and $0.00 when cart is empty).
 */
public class Cart {

    public static final int MAX_QUANTITY_PER_ITEM = 10;
    public static final double SHIPPING_COST = 5.00;
    public static final double FREE_SHIPPING_THRESHOLD = 50.00;
    public static final double SAVE20_MIN_SUBTOTAL = 100.00;

    private static final Map<String, Double> CATALOGUE = Map.of(
            "Pen", 2.00,
            "Notebook", 5.00,
            "Backpack", 40.00,
            "Headphones", 60.00
    );

    private final Map<String, Integer> items = new LinkedHashMap<>();
    private String discountCode = null;

    /**
     * Adds the given quantity of an item to the cart.
     */
    public void addItem(String item, int quantity) {
        if (!CATALOGUE.containsKey(item)) {
            throw new IllegalArgumentException("Unknown item: " + item);
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        int currentQty = items.getOrDefault(item, 0);
        int newQty = currentQty + quantity;
        if (newQty > MAX_QUANTITY_PER_ITEM) {
            throw new IllegalArgumentException(
                    "Cannot have more than " + MAX_QUANTITY_PER_ITEM + " of " + item + " in the cart"
            );
        }
        items.put(item, newQty);
    }

    /**
     * Removes an item completely from the cart.
     */
    public void removeItem(String item) {
        items.remove(item);
    }

    /**
     * Returns true if the item is currently in the cart.
     */
    public boolean containsItem(String item) {
        return items.containsKey(item);
    }

    /**
     * Returns the quantity of a specific item in the cart (0 if absent).
     */
    public int getItemQuantity(String item) {
        return items.getOrDefault(item, 0);
    }

    /**
     * Returns an unmodifiable view of the items and quantities in the cart.
     */
    public Map<String, Integer> getItems() {
        return Collections.unmodifiableMap(items);
    }

    /**
     * Returns true if the cart has no items.
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    /**
     * Applies a discount code. Valid codes are SAVE10 and SAVE20.
     * Any other code throws IllegalArgumentException("Invalid code").
     */
    public void applyDiscountCode(String code) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Invalid code");
        }
        String normalized = code.trim();
        if (!"SAVE10".equals(normalized) && !"SAVE20".equals(normalized)) {
            throw new IllegalArgumentException("Invalid code");
        }
        this.discountCode = normalized;
    }

    /**
     * Clears any applied discount code.
     */
    public void clearDiscountCode() {
        this.discountCode = null;
    }

    /**
     * Clears the cart completely.
     */
    public void clear() {
        items.clear();
        discountCode = null;
    }

    /**
     * Calculates the raw subtotal before discounts and shipping.
     */
    public double getSubtotal() {
        double sum = 0.0;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            sum += CATALOGUE.get(entry.getKey()) * entry.getValue();
        }
        return round(sum);
    }

    /**
     * Calculates the discount amount based on the active discount code and subtotal.
     */
    public double getDiscountAmount() {
        double subtotal = getSubtotal();
        if (discountCode == null || subtotal == 0.0) {
            return 0.0;
        }
        if ("SAVE10".equals(discountCode)) {
            return round(subtotal * 0.10);
        }
        if ("SAVE20".equals(discountCode) && subtotal >= SAVE20_MIN_SUBTOTAL) {
            return round(subtotal * 0.20);
        }
        return 0.0;
    }

    /**
     * Calculates the subtotal after applying any eligible discount.
     */
    public double getDiscountedSubtotal() {
        return round(getSubtotal() - getDiscountAmount());
    }

    /**
     * Calculates shipping cost:
     * - $0.00 when the cart is empty
     * - $0.00 when the discounted subtotal is $50.00 or more
     * - $5.00 otherwise
     */
    public double getShipping() {
        if (items.isEmpty()) {
            return 0.0;
        }
        return getDiscountedSubtotal() >= FREE_SHIPPING_THRESHOLD ? 0.0 : SHIPPING_COST;
    }

    /**
     * Calculates the final total (discounted subtotal + shipping).
     */
    public double getTotal() {
        if (items.isEmpty()) {
            return 0.0;
        }
        return round(getDiscountedSubtotal() + getShipping());
    }

    private static double round(double value) {
        return BigDecimal.valueOf(value)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }
}
