package test; 

import org.junit.Before;
import org.junit.Test;

import inventoryManager.InventoryManager;
import salableProduct.SalableProduct;
import storeFront.StoreFront;

import static org.junit.Assert.*;
/**
 * Creates the InvetoryManger Test class to add
 * products into the inventory and test loading 
 * and saving to a JSON file
 */
public class InventoryManagerTest {
    
    private InventoryManager inventoryManager;
    private StoreFront storeFront;
    /**
     * Creates the setup for a new Store Front and
     * Inventory Manager for the program
     */  
    @Before
    public void setUp() {
        /**
         *  Initialize or Mock StoreFront and InventoryManager instance before each test
         */
        storeFront = new StoreFront(); // Assuming StoreFront has a suitable default constructor
        inventoryManager = new InventoryManager(storeFront);
    }
    /**
     * Creates the test to add a product to 
     * the inventory with the name, description,
     * price, quantity, and quantity purchased
     */   
    @Test
    public void testAddProduct() {
        SalableProduct product = new SalableProduct("TestProduct", "Description", 10.0, 5, 0); // Initialize or Mock SalableProduct
        inventoryManager.addProduct(product);
        
        // Check whether the added product is present in the productList
        assertTrue(inventoryManager.getProductList().contains(product));
    }
    /**
     * Creates the testability to find the products
     * by their attribute of their name 
     */
    @Test
    public void testFindProductByName() {
        SalableProduct product = new SalableProduct("TestProduct", "Description", 10.0, 5, 0); // Initialize or Mock SalableProduct
        product.setName("TestProduct"); // Assuming setName method is present in SalableProduct class
        inventoryManager.addProduct(product);
        
        // Check whether the correct product is returned
        assertEquals(product, inventoryManager.findProductByName("TestProduct"));
    }
    /**
     * Creates the testability to load the
     * inventory from a JSON file
     */   
    @Test
    public void testLoadInventoryFromJsonFile() {
        // Assuming there is a JSON file "testInventory.json" with known content
        inventoryManager.loadInventoryFromJsonFile("testInventory.json");
        
        // Asserts to check whether the productList has been loaded correctly
        // This may involve checking the size of the productList and/or whether
        // the productList contains expected products.
    }
    /**
     * Creates the testability to save the
     * inventory from a JSON file
     */  
    @Test
    public void testSaveInventoryToJsonFile() {
        // Here, you can add some products to inventoryManager and then call
        // saveInventoryToJsonFile() method, and finally check whether the file
        // has been created successfully and contains the expected content.
    }
    
    // Similar detailed tests can be created for other methods of InventoryManager
}
