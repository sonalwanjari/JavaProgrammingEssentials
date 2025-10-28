
package TestCodes;

import java.util.ArrayList;

public class July30 {
    public static void main(String[] args) {

        ArrayList<String> itemsToBuy = new ArrayList<>();

        itemsToBuy.add("Book");
        itemsToBuy.add("Pen");

        ArrayList<String> newItems = new ArrayList<>();

        newItems.add("Copy");
        newItems.add("Pencil");

        itemsToBuy.addAll(newItems);

        System.out.println("New List" + itemsToBuy);

      //  System.out.println("Do we have this ? "+itemsToBuy("Pen")+newItems.contains("Pen"));


        newItems.remove("Copy");

        System.out.println(newItems.size());


    }
}
