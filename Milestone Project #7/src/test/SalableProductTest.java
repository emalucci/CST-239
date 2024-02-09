package test;

import static org.junit.Assert.*;

import org.junit.Test;

import salableProduct.SalableProduct;

import org.junit.Before;
/**
 * Creates the SalableProductTest Class
 * for testing purposes 
 */
public class SalableProductTest {
    private SalableProduct product;
/**
 * Creates the new product for the inventory
 */
    @Before
    public void setUp() {
        product = new SalableProduct("TestProduct", "Description", 10.0, 5, 0);
    }
    /**
     * Creates the getName function to 
     * get the name of the products
     */
    @Test
    public void testGetName() {
        assertEquals("TestProduct", product.getName());
    }
    /**
     * Creates the getDescription function to
     * get the descriptions of the products
     */
    @Test
    public void testGetDescription() {
        assertEquals("Description", product.getDescription());
    }
    /**
     * Creates the GetPrice function to
     * get the Price of the products
     */
    @Test
    public void testGetPrice() {
        assertEquals(10.0, product.getPrice(), 0.0);
    }
    /**
     * Creates the GetQuantity function to
     * get the Quantity of the products
     */
    @Test
    public void testGetQuantity() {
        assertEquals(5, product.getQuantity());
    }
    /**
     * Creates the GetQuantityPurchased function to
     * get the Quantity Purchased of the products
     */
    @Test
    public void testGetQuantityPurchased() {
        assertEquals(0, product.getQuantityPurchased());
    }
    /**
     * Creates the test Setters for the creating 
     * the two new products with set values
     */
    @Test
    public void testSetters() {
        product.setName("NewName");
        product.setDescription("NewDescription");
        product.setPrice(20.0);
        product.setQuantity(10);
        product.setQuantityPurchased(2);

        assertEquals("NewName", product.getName());
        assertEquals("NewDescription", product.getDescription());
        assertEquals(20.0, product.getPrice(), 0.0);
        assertEquals(10, product.getQuantity());
        assertEquals(2, product.getQuantityPurchased());
    }
    /**
     * Creates the CompareTo function to
     * compare products
     */
    @Test
    public void testCompareTo() {
        SalableProduct otherProduct = new SalableProduct("testproduct", "Description", 10.0, 5, 0);
        assertEquals(0, product.compareTo(otherProduct));
    }
    /**
     * Creates the ToString for testing
     * purposes 
     */
    @Test
    public void testToString() {
        String expectedString = "Name: TestProduct, Description: Description, Price: $10.0, Quantity: 5, Quantity Purchased: 0";
        assertEquals(expectedString, product.toString());
    }
}
