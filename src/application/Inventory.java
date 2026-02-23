package application;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Inventory
 * ---------
 * This class manages a collection of InventoryItem objects.
 * It allows products to be added, removed, updated, and searched.
 */
public class Inventory {

    // List that stores all inventory items
    private ArrayList<InventoryItem> products;

    // Name of the inventory (ex: Main Inventory)
    private String inventoryName;

    // Date when the inventory was last updated
    private LocalDate lastUpdated;

    /**
     * Creates a new Inventory object with a name.
     * Initializes the product list and sets the current date.
     *
     * @param inventoryName name of the inventory
     */
    public Inventory(String inventoryName) {
        this.inventoryName = inventoryName;
        this.products = new ArrayList<>();
        this.lastUpdated = LocalDate.now();
    }

    /**
     * Adds a new product to the inventory.
     * Updates the last updated date.
     *
     * @param product the InventoryItem to add
     */
    public void addProduct(InventoryItem product) {
        products.add(product);
        lastUpdated = LocalDate.now();
    }

    /**
     * Removes a product from the inventory using its product ID.
     */
    public boolean removeProduct(String productId) {
        for (InventoryItem item : products) {
            if (item.getProductId().equals(productId)) {
                products.remove(item);
                lastUpdated = LocalDate.now();
                return true;
            }
        }
        return false;
    }

    /**
     * Updates the quantity and price of a product.
     */
    public boolean updateProduct(String productId, int quantity, double price) {
        for (InventoryItem item : products) {
            if (item.getProductId().equals(productId)) {
                item.setQuantity(quantity);
                item.setPrice(price);
                lastUpdated = LocalDate.now();
                return true;
            }
        }
        return false;
    }

    /**
     * Searches for a product in the inventory by product ID.
     */
    public InventoryItem searchProduct(String productId) {
        for (InventoryItem item : products) {
            if (item.getProductId().equals(productId)) {
                return item;
            }
        }
        return null;
    }

    /**
     * Returns the list of all products in the inventory.
     */
    public ArrayList<InventoryItem> getAllProducts() {
        return products;
    }

    /**
     * Returns the total number of products in the inventory.
     */
    public int getTotalItems() {
        return products.size();
    }

    /**
     * Checks if the inventory is empty.
     */
    public boolean isEmpty() {
        return products.isEmpty();
    }
}
