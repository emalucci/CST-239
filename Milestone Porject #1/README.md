Screencast Link: 

[Recording-20231215_080141.webm](https://mygcuedu6961-my.sharepoint.com/:v:/g/personal/emalucci_my_gcu_edu/EZsSkFNAnKBMtFM6hJ3LzHcB9JOxFkI3cuwQh-YGMYeLjg?e=DGDKo8&nav=eyJyZWZlcnJhbEluZm8iOnsicmVmZXJyYWxBcHAiOiJTdHJlYW1XZWJBcHAiLCJyZWZlcnJhbFZpZXciOiJTaGFyZURpYWxvZy1MaW5rIiwicmVmZXJyYWxBcHBQbGF0Zm9ybSI6IldlYiIsInJlZmVycmFsTW9kZSI6InZpZXcifX0%3D)

Second attempt at screencast:

https://screenpal.com/watch/c0lDoHVHewz

Retail Store Program

This is a Java Store Front that simulates a basic shopping experience for one user. The program lets the user manage inventory, add items to a cart, and check out. 
Structure of Project Packages

Menu Package:
This package contains the main class StoreFront class. This class allows the user to initialize inventory, add products to the storefront, and create a shopping cart for the user to add items to, it will add products, and check out after the program runs completely. This class calls all other classes to do the background work such as checking if the item is in stock, sending the total for the products selected and outputting the statements to the user.

Inventory: 
This package manages salable product inventory with the InventoryManager class. It will let the user add, remove, and search for inventory items. It will also pass that information back onto the main package.

Shopping: 
This package holds the ShoppingCart class and represents the shopping cart one would use at a store or an online retailer shop. It will also allow the user to add and remove products in quantities. In addition, it will calculate the cart total, and when the total is processed to will print out the checkout statement.

Salable: 
This package holds the Store-saleable products class. This will hold the name, description, price, and quantity of the products added in the package called Menu. After that, it will store these attributes for later use, so that they can be passed along in the program through call/get statements.

How to Use

Adding Products to Inventory: 
In the StoreFront class's main method, the user can use the addProduct method to create instances of Salable products and add them to inventory. This will be passed onto the InventoryManager's package to be used later in the project.

Adding Products to the Shopping Cart: 
After adding products, the program will create a new instance of ShoppingCart. This will then use the addItem method to add products with quantities to the cart.

Shopping Cart Total Price: 
The ShoppingCart class's getTotalPrice method calculates the cart's total price. After it calculates the total prices for the products selected it pass that value back to the main class and that main class output a statement saying the total amount is and then asks the user to pay the amount listed above.
