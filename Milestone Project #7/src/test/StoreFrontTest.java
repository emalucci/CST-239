package test;

import org.junit.Before;
import org.junit.Test;

import inventoryManager.InventoryManager;
import salableProduct.SalableProduct;
import shoppingCart.ShoppingCart;
import storeFront.StoreFront;

import static org.junit.Assert.*;
/**
 * Creates the StoreFront class with private
 * classes of StoreFront, InventoryManager,
 * ShoppingCart array of salable product,
 * and SalableProduct
 */
public class StoreFrontTest {
    private StoreFront storeFront;
    private InventoryManager inventoryManager;
    private ShoppingCart<SalableProduct> cart;
    private SalableProduct product;
    /**
     * Creates the setUp function for
     * test purposes 
     */
    @Before
    public void setUp() {
        storeFront = new StoreFront();
        inventoryManager = new InventoryManager(storeFront);
        cart = new ShoppingCart<>();
        product = new SalableProduct("TestProduct", "Description", 10.0, 4, 0);
        product.setName("TestProduct");
        product.setPrice(10.0);
        product.setQuantity(2);
    }
    /**
     * Creates the PurchaseProduct function for
     * test purposes 
     */
    @Test
    public void testPurchaseProduct() {
        inventoryManager.addProduct(product);
        storeFront.purchaseProduct(product, cart, 0);
        
        assertEquals(2, product.getQuantity());
        assertEquals(0, cart.getQuantityInCart(product));
    }
    /**
     * Creates the CancelPurchase function for
     * test purposes 
     */
    @Test
    public void testCancelPurchase() {
        inventoryManager.addProduct(product);
        storeFront.purchaseProduct(product, cart, 2);
        storeFront.cancelPurchase(product, cart, 2);

        assertEquals(2, product.getQuantity());
        assertEquals(0, cart.getQuantityInCart(product));
    }
    /**
     * Creates the SortProductsByNameAscending function for
     * test purposes 
     */
    @Test
    public void testSortProductsByNameAscending() {
        
    }
}
