package application;

/**
 * InventoryValidator
 * ------------------
 * This class contains helper methods used to validate
 * inventory-related data such as product IDs, quantities,
 * and prices.
 *
 * All methods are static because this class does not
 * need to create objects.
 */
public class InventoryValidator {

    /**
     * Checks if a product ID is valid.
     * A valid product ID cannot be null or empty.
     */
    public static boolean isValidProductId(String productId) {
        return productId != null && !productId.trim().isEmpty();
    }

    /**
     * Checks if the quantity value is valid.
     * Quantity must be zero or greater.
     */
    public static boolean isValidQuantity(int quantity) {
        return quantity >= 0;
    }

    /**
     * Checks if the price value is valid.
     * Price must be zero or greater.
     */
    public static boolean isValidPrice(double price) {
        return price >= 0.0;
    }
}
