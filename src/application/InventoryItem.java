package application;

/**
 * InventoryItem
 * -------------
 * This class represents a single item stored in the inventory.
 * It holds basic information such as the product ID, name,
 * quantity, price, and description.
 */
public class InventoryItem {

    // Stores the unique ID for the product
    private String productId;

    // Stores the name of the product
    private String name;

    // Stores how many units of the product are available
    private int quantity;

    // Stores the price of one unit of the product
    private double price;

    // Stores a short description of the product
    private String description;

    /**
     * Constructor
     * -----------
     * Creates a new InventoryItem object and initializes
     * all of its fields with the provided values.
     *
     * @param productId unique identifier for the product
     * @param name name of the product
     * @param quantity number of items available
     * @param price price per item
     * @param description short description of the product
     */
    public InventoryItem(String productId, String name,
                         int quantity, double price, String description) {
        this.productId = productId;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.description = description;
    }

    /**
     * Returns the product ID.
     */
    public String getProductId() {
        return productId;
    }

    /**
     * Updates the product ID.
     */
    public void setProductId(String productId) {
        this.productId = productId;
    }

    /**
     * Returns the product name.
     */
    public String getName() {
        return name;
    }

    /**
     * Updates the product name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the quantity of the product in inventory.
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Updates the quantity of the product.
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Returns the price of one unit of the product.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Updates the price of the product.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Returns the description of the product.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Updates the product description.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Checks whether the product is currently in stock.
     */
    public boolean isInStock() {
        return quantity > 0;
    }

    /**
     * Returns a readable string version of the inventory item.
     */
    @Override
    public String toString() {
        return "[" + productId + "] " + name + " - Qty: " + quantity + ", $" + price;
    }
}
