package application;

/**
 * Product
 * This class represents a basic product in the system.
 * It stores information such as the product ID, name,
 * quantity, price, category, and description.
 */
public class Product {

    // Unique identifier for the product
    private String productId;

    // Name of the product
    private String name;

    // Number of items available
    private int quantity;

    // Price of a single item
    private double price;

    // Category the product belongs to
    private String category;

    // Description of the product
    private String description;

    /**
     * Creates a new Product object using the provided values.
     *
     * @param productId unique ID for the product
     * @param name name of the product
     * @param quantity number of items available
     * @param price price of one item
     * @param category product category
     * @param description short description of the product
     */
    public Product(String productId, String name, int quantity,
                   double price, String category, String description) {
        this.productId = productId;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.category = category;
        this.description = description;
    }

    /**
     * Returns the category of the product.
     */
    public String getCategory() {
        return category;
    }

    /**
     * Updates the category of the product.
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * Calculates the total value of this product
     * based on quantity and price.
     */
    public double getItemValue() {
        return quantity * price;
    }

    /**
     * Returns a readable string representation
     * of the product.
     */
    @Override
    public String toString() {
        return name + " (" + productId + ") - Qty: " + quantity + ", $" + price;
    }
}
