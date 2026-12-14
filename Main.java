import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args) {
        /**
         * Main method that creates an array list to store the items, then uses a switch statement to add the selected items to the array list
         * @param args
         * @return void
         */

        ArrayList<Item> items = new ArrayList<Item>();  // ArrayList to represent the user's shopping list
        Scanner scan = new Scanner(System.in);
        int numberChoice = 0;

        String[] availableItems = {     // String array of available items to buy
            "Bread", "Eggs", "Milk", "Chicken", "Beef",
            "Fish", "Broccoli", "Carrots", "Lettuce", "Pasta",
            "Rice", "Salt", "Pepper", "Yoghurt", "Crisps",
            "Cake", "Cereal", "Onions", "Avocado", "Teabags"
        };

        ShoppingList list = new ShoppingList();

        list.displayMenu(availableItems, items);   // displaying the menu of options
        
        while(numberChoice < 22) {  // looping until user has completed their shopping list
            
            boolean input = false;
            while(!input)
                try {
                    numberChoice = scan.nextInt();
                    input = true;
                }
                catch (InputMismatchException e) {
                    System.out.println("Please enter a number:");
                    scan.next();
                }

            if(numberChoice >= 1 && numberChoice <= availableItems.length) {
                String item = availableItems[numberChoice - 1];
                list.addItem(item, items, scan);    // adding the item to the user's shopping list
            }
            else if(numberChoice == 21) {
                list.removeItem(items, scan);   // removing selected item from the user's shopping list
            }
            else if(numberChoice == 22) {
                if(items.size() == 0) {
                    System.out.println("\nYour completed shopping list is empty.");
                    numberChoice++;
                }
                else {
                    System.out.println("\nYour completed shopping list: " + items);
                    numberChoice++; // stops looping as list is now completed
                }
            }
            else if(numberChoice == 0) {
                list.displayMenu(availableItems, items); // displaying the menu if the user wants to see the options again
            }
            else {
                System.out.println("Please enter a valid input.");  // invalid input
                numberChoice = 0;
            }
        }
        scan.close();
    }
}
