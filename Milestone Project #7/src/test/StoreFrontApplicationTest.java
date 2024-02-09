package test;

import org.junit.Before;
import org.junit.Test;

import app.StoreFrontApplication;
import salableProduct.SalableProduct;
import shoppingCart.ShoppingCart;
import storeFront.StoreFront;

import static org.junit.Assert.*;
/**
 * Creates the StoreFrontApplication class to 
 * run for testing purposes
 */
public class StoreFrontApplicationTest {

    private StoreFront store;
    private ShoppingCart<SalableProduct> cart;
    private StoreFrontApplication app;
    /**
     * Creates the setUp function for
     * test purposes, which creates new
     * instances of the StoreFront array, 
     * ShoppingCart, and StoreFrontApplication
     */
    @Before
    public void setup() {
        
        this.store = new StoreFront(); 
        this.cart = new ShoppingCart<>();
        this.app = new StoreFrontApplication();
    }
    /**
     * Creates the EmptyCart function for
     * test purposes 
     */
    @Test
    public void testEmptyCart() {
        // Arrange
        String productName = "sampleProduct";
        
        
        // Assume a simpler version of SalableProduct suitable for tests
        SalableProduct product = new SalableProduct("TestProduct", "Description", 10.0, 5, 0); 
        store.getInventoryManager().addProduct(product);
        
        // Assert
        // Verify that product is not in the cart cart
        assertNull("Product should not be found in cart",
                cart.findProductByName(productName)); }
}
