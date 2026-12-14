import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ShoppingList {
    public void displayMenu(String[] availableItems, ArrayList<Item> items) {
        /**
         * Method that displays the available items and prompts the user to enter a number to select an item
         * @param availableItems - array of the items available to buy
         * @param items - the user's shopping list stored as an arraylist
         * @return void
         */

        System.out.println("\nEnter a number to add an item to your shopping list:\n");

        for(int i=0;i < availableItems.length;i++){
            System.out.printf("[%d] %s\n", i+1, availableItems[i]);
        }
        System.out.println("[21] Remove item\n[22] Finish list");

        if(items.size() == 0){
            System.out.println("\nYour list is empty. Enter a number to update your list!"); 
        }
        else {
            System.out.println("\nYour current list: " + items);
            System.out.println("Enter another number to update your list (Enter '0' if you'd like to see the menu again):");
        }
    }

    public Item findItem(String name, ArrayList<Item> items) {
        /**
         * Method that checks to see if an item is already in a user's shopping list in order to decide whether to add it to the list or increase a quantity
         * @param name - name of the item
         * @param items - the user's shopping list
         * @return Item - either returns the found item in the user's list or null
         */
        for(Item product : items) {
            if(product.getName().equalsIgnoreCase(name)) {
                return product;
            }
        }
        return null;
    }

    public void addItem(String listItem, ArrayList<Item> items, Scanner scan) {
        /**
         * Method which adds an item to the users shopping list. User can select how many of the same item they want added to their list
         * @param item - the item
         * @param items - the user's shopping list
         * @param scan - the Scanner object
         * @return void
         */
         
        System.out.println("\nEnter the quantity needed:");
        boolean input = false;
        int quantity = 0;
            while(!input)
                try {   // try catch block to ensure user enters a number
                    quantity = scan.nextInt(); 
                    while(quantity <= 0) {
                        System.out.println("Please enter a quantity that's greater than 0.");
                        quantity = scan.nextInt();
                    }
                    input = true;   // loops until user enters an appropriate quantity value than is greater than 0
                }
                catch (InputMismatchException e) {
                    System.out.println("Please enter a number:");
                    scan.next();
                }
        
        Item newItem = new Item(listItem, quantity);    // item that is to be added to the shopping list
        Item existingItem = findItem(listItem, items);  // checking to see if the item is already inside the shopping list

        if(existingItem != null) {
            existingItem.increaseQuantity(quantity);    // if item is already in the list, the item's quantity is increased
        }
        else {
            items.add(newItem); // if it's not already in the list, it is added as an element
        }
        
        System.out.println("\nYour current list: " + items);
        System.out.println("Enter another number to update your list (Enter '0' if you'd like to see the menu again):");
    }

    public void removeItem(ArrayList<Item> items, Scanner scan) {
        /**
         * Method which removes an item from the user's shopping list. User can select how many of the same item they want removed from their list
         * @param items - the user's shopping list
         * @param scan - the Scanner object
         * @return void
         */
        String choice = "y";
        String removeItem = "";
        if(items.size() == 0) {
            System.out.println("\nYour list is currently empty. Please choose another option.");
            choice = "n";
        }
        while(choice.equalsIgnoreCase("y")){    

            System.out.println("\nWhat would you like to remove?");
            removeItem = scan.next();
            removeItem = removeItem.substring(0,1).toUpperCase() + removeItem.substring(1).toLowerCase();   // capitlises the user's input to ensure it matches the items in the available item list

            Item foundItem = findItem(removeItem, items);   // checking to see if the item is present in the user's shopping list

            if(foundItem == null){
                System.out.println("\nThat item is not in your list.");   // the item is not in the user's list, so they receive an error message
                System.out.println("Your current list: " + items);
                System.out.println("Enter another number to update your list (Enter '0' if you'd like to see the menu again):");
                break;
            }

            System.out.println("\nHow many would you like to remove?");
            boolean input = false;
            int amount = 0;
            while(!input)
                try {
                    amount = scan.nextInt();
                    input = true;
                }
                catch (InputMismatchException e) {
                    System.out.println("Please enter a number:");
                    scan.next();
                }
        
            foundItem.decreaseQuantity(amount); // item quantity is decreased by the amount the user specified
            if(foundItem.getQuantity() <= 0) {
                items.remove(foundItem);    // item is removed is quantity becomes less than or equal to 0
            }

            System.out.println("\nItem removed. Your current list: " + items);
            System.out.println("Would you like to remove more items? ('Yes' = y, 'No' = n)");   // user is asked if they would like to remove additional items
            choice = scan.next();

            while(!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")) {
                System.out.println("Please enter the 'y' key for yes and the 'n' key for no."); // loop to ensure user enters a valid input ('y' key or 'n' key)
                choice = scan.next();
            }

            if(choice.equalsIgnoreCase("n")) {
                System.out.println("\nYour current list: " + items);
                System.out.println("Enter another number to update your list (Enter '0' if you'd like to see the menu again):");    // user is brought back to main menu if they choose no
            }
        }    
    }
}
