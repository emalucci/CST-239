package Menu;
/**
 * Author: Evan Malucci
 */
/**
 * Import the Salable class from the "Menu" package
 */
import salable.Salable;

/**
 *  Import the Inventory class from the "Menu" package
 */
import inventory.InventoryManager;

/**
 * Import the ShoppingCart class from the "Menu" package
 */
import shopping.ShoppingCart;
/**
 * Creates the storeFront Class
 */
public class StoreFront {
    /**
     * Default constructor for the StoreFront class.
     */
    public StoreFront() {
       
    }
    /**
     * The main method of the store front application.
     * It creates an instance of InventoryManager, adds some salable products to the inventory,
     * creates an instance of ShoppingCart, adds products to the cart, and performs checkout.
     *
     * @param args The command-line arguments (not used in this application).
     */
    public static void main(String[] args) {
        /**
         * Create an instance of InventoryManager
         */
        InventoryManager inventory = new InventoryManager();

        /**
         * Create some salable products and add them to the inventory
         */
        Salable product1 = new Salable("Product 1", "Description for Product 1", 17.99, 30);
        Salable product2 = new Salable("Product 2", "Description for Product 2", 12.99, 5);

        inventory.addProduct(product1);
        inventory.addProduct(product2);

        /**
         *  Create an instance of ShoppingCart
         */
        ShoppingCart shoppingCart = new ShoppingCart();

        /**
         *  Add products to the shopping cart
         */
        shoppingCart.addItem(product1, 3);
        shoppingCart.addItem(product2, 4);

        /**
         *  Display the total price in the shopping cart
         */
        System.out.println("Total Price in Cart: $" + shoppingCart.getTotalPrice());

        // Perform checkout
        shoppingCart.checkout();
    }
}