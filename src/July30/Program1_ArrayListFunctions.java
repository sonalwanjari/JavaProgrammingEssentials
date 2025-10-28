package July30;

import java.util.ArrayList;
import java.util.Collection;

public class Program1_ArrayListFunctions {
    public static void main(String[] args) {

        // Creating an ArrayList of type String to store list of items
        Collection<String> itemsList = new ArrayList<>();
        itemsList.add("Rice");itemsList.add("Wheat");itemsList.add("Oil");
        itemsList.add("Salt");itemsList.add("Oil"); // duplicate added
        System.out.println("First List: " + itemsList);
        // Using contains to check any value -
        System.out.println("Check for Oil? " + itemsList.contains("Oil"));// true
        System.out.println("Check for Cake? " + itemsList.contains("Cake")); // true
        // Using remove to eliminate an item from list, this removes only the first 'OIL'
        itemsList.remove("Oil");
        System.out.println("After Removing Oil: " + itemsList); // [Rice, Wheat, Salt, Oil]
        //Creating another Collection of type String - Second List
        Collection<String> weItems = new ArrayList<>();
        weItems.add("Milk");
        weItems.add("Bread");
        System.out.println("Second List: "+weItems);
        // Adding Second list to the First List
        itemsList.addAll(weItems); // add Milk and Bread to the first list
        System.out.println("After Adding list 2 Weekend Items: \n" + itemsList);
        // Remove all weekend items using removeAll()
        itemsList.removeAll(weItems);
        System.out.println("After removing Weekend Items: " + itemsList); // Milk and Bread gone
        // Check size of the First List
        System.out.println("Final Item Count: " + itemsList.size());
    }
}
