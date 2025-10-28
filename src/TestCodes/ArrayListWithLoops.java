package TestCodes;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListWithLoops {
    public static void main(String[] args) {

        ArrayList<Object> items = new ArrayList<>();

        items.add("Harry Potter");
        items.add(31);
        items.add(31.07);
        items.add(false);

        // For Loop
        for (int i = 0 ; i < items.size() ; i++){
            System.out.println("For Loop " + items.get(i));
        }

        //Enhanced for Loop
        for (Object check : items) {
            System.out.println("For Each Loop " + check);
        }

        // Iterator
        Iterator<Object> itrLoop = items.iterator();
        while (itrLoop.hasNext()) {
            System.out.println("Using iterator :" + itrLoop.next());
        }
    }



    }
