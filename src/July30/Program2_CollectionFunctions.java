package July30;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Program2_CollectionFunctions {
    public static void main(String[] args) {

        // Creating Array List of type Integer
        List<Integer> itemPrices = new ArrayList<>();
        itemPrices.add(120);
        itemPrices.add(45);
        itemPrices.add(85);
        itemPrices.add(10);

        System.out.println("\nPrices: " + itemPrices);

        // Sort the Integer Prices
        Collections.sort(itemPrices);
        System.out.println("Sorted Prices: " + itemPrices);

        // Reverse the list (highest to lowest)
        Collections.reverse(itemPrices);
        System.out.println("Reversed Prices: " + itemPrices);

        // Find min and max price
        System.out.println("Cheapest Item Price: " + Collections.min(itemPrices));
        System.out.println("Costliest Item Price: " + Collections.max(itemPrices));

    }
}

