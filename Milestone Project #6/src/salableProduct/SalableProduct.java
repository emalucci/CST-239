package salableProduct;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * Creates the SalaleProduct class that implements
 * the Comparable method for the SalableProducts
 */
public class SalableProduct implements Comparable<SalableProduct> {
    private String name;
    private String description;
    private double price;
    private int quantity;
    private int quantityPurchased;
/**
 * 
 * @param name creates the parameters for the JSON file for name
 * @param description creates the parameters for the JSON file for 
 * @param price creates the parameters for the JSON file for price
 * @param quantity creates the parameters for the JSON file for quantity
 * @param quantityPurchased creates the parameters for the JSON file for
 * purchase quantity 
 */
    @JsonCreator
    public SalableProduct(@JsonProperty("name") String name,
                          @JsonProperty("description") String description,
                          @JsonProperty("price") double price,
                          @JsonProperty("quantity") int quantity,
                          @JsonProperty("quantityPurchased") int quantityPurchased) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
        this.quantityPurchased = quantityPurchased;
    }
    /**
     * 
     * @return gets the value for the name of the
     * item in the JSON file
     */
    public String getName() {
        return name;
    }
    /**
     * 
     * @return gets the value for the description of the
     * item in the JSON file
     */
    public String getDescription() {
        return description;
    }
    /**
     * 
     * @return gets the value for the price of the
     * item in the JSON file
     */
    public double getPrice() {
        return price;
    }
    /**
     * 
     * @return gets the value for the quantity of the
     * item in the JSON file
     */
    public int getQuantity() {
        return quantity;
    }
    /**
     * 
     * @return gets the value for the of number of the
     * item about to be purchased
     */
    public int getQuantityPurchased() {
        return quantityPurchased;
    }
/**
 * 
 * @param name set the parameters for 
 * setting the name for item to be later
 * called in the program in the inventory
 * manager
 */
    public void setName(String name) {
        this.name = name;
    }
/**
 * 
 * @param description set the parameters for 
 * setting the description for item to be later
 * called in the program in the inventory
 * manager
 */
    public void setDescription(String description) {
        this.description = description;
    }
/**
 * 
 * @param price set the parameters for 
 * setting the price for item to be later
 * called in the program in the inventory
 * manager
 */
    public void setPrice(double price) {
        this.price = price;
    }
/**
 * 
 * @param quantity set the parameters for 
 * setting the quantity for item to be later
 * called in the program in the inventory
 * manager
 */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
/**
 * 
 * @param quantityPurchased
 * set the parameters for 
 * setting the number of items to be 
 * purchased in shopping cart
 *  
 */
    public void setQuantityPurchased(int quantityPurchased) {
        this.quantityPurchased = quantityPurchased;
    }

    @Override
    public int compareTo(SalableProduct otherProduct) {
        // Compare based on the name, ignoring case
        return this.name.compareToIgnoreCase(otherProduct.getName());
    }
    
    @Override
    public String toString() {
        return "Name: " + name + ", Description: " + description + ", Price: $" + price + ", Quantity: " + quantity + ", Quantity Purchased: " + quantityPurchased;
    }
}
