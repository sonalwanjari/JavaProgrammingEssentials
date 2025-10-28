package TestCodes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayVsCollection {
    public static void main(String[] args) {
        // Array - fixed size
        String[] cities = new String[3];
        cities[0] = "Italy";
        cities[1] = "Germany";
        cities[2] = "England";
        // cities[3] = "Grapes"; // Will throw ArrayIndexOutOfBoundsException bcz array size is 3

        // Collection - dynamic size
        ArrayList<String> fruitsList = new ArrayList<>();
        fruitsList.add("Italy");
        fruitsList.add("Germany");
        fruitsList.add("Poland");
        fruitsList.add("Grapes"); // Dynamic addition possible.

        System.out.println("Fruits in Collection: " + fruitsList);

        List<Integer> num = new ArrayList<>();
        num.add(20); num.add(30); num.add(40);
        System.out.println(num);

        Collections.sort(num);
        System.out.println(num);

        Collections.min(num); Collections.max(num);

        Collections.reverse(num);
        

    }
}
