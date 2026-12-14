public class Item {     // item class to represent an item in a user's shopping list

    private String name;
    private int quantity;

    public Item(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public String getName() {   // getter methods
        return this.name;
    }
    
    public int getQuantity() {
        return this.quantity;
    }

    public void setName(String name) {  // setter methods
        this.name = name;
    }

    public void setQuantity(int quantity) { // setting the initial quantiy of the item in the shopping list
        this.quantity = quantity;
    }

    public void increaseQuantity(int quantity) {    // increasing the quantity value of an item
        this.quantity+=quantity;
    }
    
    public void decreaseQuantity(int quantity) {    // decreasing the quantity value of an item
        this.quantity-=quantity;
    }
    
    @Override
    public String toString() {
        if(quantity > 1) {
            return name + " x " + quantity;     // toString() method that returns the item as a string as well as the displaying quantity of the item if it's greater than 1
        }
        else {
            return name;
        }
    }
}
