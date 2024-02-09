package app;

import java.util.Scanner;
import salableProduct.SalableProduct;
import shoppingCart.ShoppingCart;
import storeFront.StoreFront;
/**
 * Creates the main string and StoreApplication class, 
 * from which the whole program runs and calls and sends
 * information to and from 
 */
public class StoreFrontApplication {
	/**
	 * 
	 * @param args holds the main arguments for the 
	 * class and loads the storefront for the users and 
	 * acts as the medium in which the program runs through
	 */
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
			// Create a store front instance
			StoreFront store = new StoreFront();

			// Initialize the store with the initial inventory from the JSON file
			store.getInventoryManager().loadInventoryFromJsonFile("inventory.json");

			// Create a shopping cart instance
			ShoppingCart<SalableProduct> cart = new ShoppingCart<>();

			System.out.println("Welcome CST-239 Class Shop,");
			System.out.println("1. View Inventory");
			System.out.println("2. Purchase an Item");
			System.out.println("3. Cancel your Purchase");
			System.out.println("4. View Cart");
			System.out.println("5. Cancel Cart");
			System.out.println("6. Checkout/Exit");

			boolean running = true;
			while (running) {
			    System.out.print("Enter the action number: ");
			    
			    int choice = scanner.nextInt();
			    scanner.nextLine(); // Consume the newline

			    switch (choice) {
			        case 1:
			        	   System.out.println("View Inventory:");
			        	   System.out.println("Name\t\tDescription\t\tPrice\tQuantity");
				            for (SalableProduct product : store.getInventoryManager().getProductList()) {
				            	 System.out.println(product.getName() + "\t" + product.getDescription() + "\t" + product.getPrice() + "\t" + product.getQuantity());
						      }
				            break;

			        case 2:
			            System.out.print("Enter the name of the product you want to purchase: ");
			            String productName = scanner.nextLine();
			            System.out.print("Enter the quantity: ");
			            int quantity = scanner.nextInt();
			            SalableProduct selectedProduct = store.getInventoryManager().findProductByName(productName);
			            if (selectedProduct != null) {
			                store.purchaseProduct(selectedProduct, cart, quantity);
			            } else {
			                System.out.println("Product not found.");
			            }
			            break;
			        case 3:
			        	 System.out.println("Your cart:");
				            for (SalableProduct product : cart.getCartItems()) {
				                System.out.println(product.getName());
				            }
				            System.out.print("Enter the name of the product you want to cancel: ");
				            productName = scanner.nextLine();
				            System.out.print("Enter the quantity: ");
				            quantity = scanner.nextInt();
				            selectedProduct = cart.findProductByName(productName);
				            if (selectedProduct != null) {
				                store.cancelPurchase(selectedProduct, cart, quantity);
				            } else {
				                System.out.println("Product not found in cart.");
				            }
				            break;


			        case 4:
			            System.out.println("Cart Contents:");
			            for (SalableProduct product : cart.getCartItems()) {
			                System.out.println(product.getName() + " - " + product.getQuantityPurchased() + " items");
			            }
			            System.out.println("Total Price: $" + cart.getTotalPrice());
			            break;
			            
			        case 5:
			            cart.clearCart(); // Call the clearCart method
			            System.out.println("Shopping Cart has been emptied.");
			            break;

			        case 6:
			            running = false;
			            break;

			        default:
			            System.out.println("Invalid action number.");
			            break;
			    }

			    // After each action, save the updated inventory to a new JSON file
			    store.getInventoryManager().saveInventoryToJsonFile("updated_inventory.json");
			}

			System.out.println("Item" + "\t      "    + "Quantity" + "\t        " + "Price");

			for (SalableProduct product : cart.getCartItems()) {
			    System.out.printf("%-10s\t%-10d\t$%.2f%n",
			            product.getName(), product.getQuantityPurchased(), product.getPrice());
			}

			System.out.println("\nYour Total is:\t\t\t$" + cart.getTotalPrice());
			System.out.println("Thank you for shopping at CST-239 Class Shop\n");
		}
}
}