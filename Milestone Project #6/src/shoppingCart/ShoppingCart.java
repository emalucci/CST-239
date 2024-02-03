package shoppingCart;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import salableProduct.SalableProduct;

/**
 * 
 * @param <T> creates the Generic "T" method that 
 * extends to the SalableProduct
 */
public class ShoppingCart<T extends SalableProduct> {
    private Map<T, Integer> cartItems = new HashMap<>();
    private double totalPrice = 0.0; // Running total of item prices
/**
 * 
 * @param product sets the parameters for the generic T
 * for product 
 *
 * @param quantity sets the parameters for the quantity 
 * and set it to be an integer
 */
    public void addProduct(T product, int quantity) {
        int currentQuantity = cartItems.getOrDefault(product, 0);
        cartItems.put(product, currentQuantity + quantity);
        totalPrice += product.getPrice() * quantity; // Add the price to the running total
        product.setQuantityPurchased(product.getQuantityPurchased() + quantity); // Update quantity purchased
        System.out.println("Added " + quantity + " " + product.getName() + " to cart. Total price: $" + String.format("%.2f", totalPrice));
    }
/**
 * 
 * @param product sets the parameters for the the products
 * to be removes from the care after they have been purchased 
 * or if the purchase has been canceled and it will update the
 * quantity in the inventory 
 * @param quantity sets the parameters for the products to update 
 * the quantity if the items are purchased or the purchased is 
 * canceled and items are returned to the inventory.
 */
    public void removeProduct(T product, int quantity) {
        if (cartItems.containsKey(product)) {
            int currentQuantity = cartItems.get(product);
            if (currentQuantity > quantity) {
                cartItems.put(product, currentQuantity - quantity);
                totalPrice -= product.getPrice() * quantity; // Subtract the price from the running total
                System.out.println("Removed " + quantity + " " + product.getName() + " from cart. Total price: $" + String.format("%.2f", totalPrice));
            } else if (currentQuantity == quantity) {
                cartItems.remove(product);
                totalPrice -= product.getPrice() * quantity; // Subtract the price from the running total
                System.out.println("Removed " + quantity + " " + product.getName() + " from cart. Total price: $" + String.format("%.2f", totalPrice));
            } else {
                System.out.println("Invalid quantity to remove.");
            }
        }
    }
/**
 * 
 * @return gets the total price for items
 * and returns it to the check out print
 * out statement for the console box. 
 */
    public double getTotalPrice() {
        return totalPrice;
    }
/**
 * 
 * @param product sets the parameters for the 
 * getting the quantity of items that are in the 
 * shopping cart
 * @return this returns the quantity for the items
 * that are in the cart
 */
    public int getQuantityInCart(T product) {
        return cartItems.getOrDefault(product, 0);
    }
 /**
  *    
  * @param productName sets the parameters to find the
  * the products name and then return that value
  * @return this returns the products name to the inventory
  * manager and to be displayed in the console box
  */
    public T findProductByName(String productName) {
        for (T product : cartItems.keySet()) {
            if (product.getName().equalsIgnoreCase(productName)) {
                return product;
            }
        }
        return null; // Product not found
    }
  /**
   *   
   * @return this returns the values from the array list
   * for the items that are in the cart
   */
    public List<T> getCartItems() {
        List<T> items = new ArrayList<>(cartItems.keySet());
        
        // Sort the items based on some criteria, such as name or price
        items.sort(Comparator.comparing(SalableProduct::getName, String.CASE_INSENSITIVE_ORDER));
        
        return items;
    }
/**
 * Creates the the method to clear the cart
 * and sets the total price to zero after the cart 
 * is cleared
 */
    public void clearCart() {
        cartItems.clear(); // Clear the items in the cart
        totalPrice = 0.0;   // Reset the total price to zero
    }
}