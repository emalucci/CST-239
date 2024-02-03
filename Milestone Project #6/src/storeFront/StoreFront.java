package storeFront;

import inventoryManager.InventoryManager;
import shoppingCart.ShoppingCart;
import salableProduct.SalableProduct;
import java.util.Collections;
import java.util.Comparator;

/**
 * Creates the store front class to allow for data 
 * to be passed to and from and created the inventory
 * manager 
 */
public class StoreFront {
    private InventoryManager inventoryManager;
    /**
     * creates the new instance of the inventory manager
     */
    public StoreFront() {
        inventoryManager = new InventoryManager(null);
    }
/**
 * 
 * @return this is used to return that an inventory
 *  manager is created and returns it to allow for 
 *  data to be passed to and from it
 */
    public InventoryManager getInventoryManager() {
        return inventoryManager;
    }
/**
 * 
 * @param product creates the parameters for the products
 * in the SalableProduct class
 * @param cart creates the parameters for the cart to allow for 
 * items to be added, removed and passed on to the 
 * checkout process of the program
 * @param quantity creates the parameters for the the quantity
 * of the products found when the user adds them to be purchased
 * in the cart
 */
    public void purchaseProduct(SalableProduct product, ShoppingCart<SalableProduct> cart, int quantity) {
        if (inventoryManager.getProductList().contains(product)) {
            if (product.getQuantity() >= quantity) {
                cart.addProduct(product, quantity);
                product.setQuantity(product.getQuantity() - quantity);
                System.out.println("Product purchased: " + product.getName());
            } else {
                System.out.println("Insufficient quantity in inventory for: " + product.getName());
            }
        } else {
            System.out.println("Product not found in inventory: " + product.getName());
        }
    }
/**
 * 
 * @param product creates the parameters for the products to allow
 * for them  to be removed from the cart after a canceled purchase
 * @param cart creates the  parameters for the cart to clear itself
 * after the items are removed from it after a canceled purchase 
 * @param quantity creates the parameters to update the quantity
 * of the products after the user cancels a purchase
 */
    public void cancelPurchase(SalableProduct product, ShoppingCart<SalableProduct> cart, int quantity) {
        if (cart.getCartItems().contains(product)) {
            int cartQuantity = cart.getQuantityInCart(product);
            if (cartQuantity >= quantity) {
                cart.removeProduct(product, quantity);
                product.setQuantity(product.getQuantity() + quantity);
                System.out.println("Purchase canceled, product returned to inventory: " + product.getName());
            } else {
                System.out.println("Insufficient quantity in cart for: " + product.getName());
            }
        } else {
            System.out.println("Product not found in cart: " + product.getName());
        }
    }
/**
 * Sorts items by name in Ascending order
 */
    public void sortProductsByNameAscending() {
        Collections.sort(inventoryManager.getProductList());
    }
    /**
     * Sorts items by name in Descending order
     */
    public void sortProductsByNameDescending() {
        Comparator<SalableProduct> nameComparator = Comparator.comparing(SalableProduct::getName, String.CASE_INSENSITIVE_ORDER).reversed();
        inventoryManager.getProductList().sort(nameComparator);
    }
    /**
     * Sorts items by price in Ascending order
     */
    public void sortProductsByPriceAscending() {
        Comparator<SalableProduct> priceComparator = Comparator.comparing(SalableProduct::getPrice);
        inventoryManager.getProductList().sort(priceComparator);
    }
    /**
     * Sorts items by name in Descending order
     */
    public void sortProductsByPriceDescending() {
        Comparator<SalableProduct> priceComparator = Comparator.comparing(SalableProduct::getPrice).reversed();
        inventoryManager.getProductList().sort(priceComparator);
    }
}