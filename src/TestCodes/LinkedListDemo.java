package TestCodes;
import java.util.*;

public class LinkedListDemo {
    public static void main(String[] args) {

        LinkedList<Object> tasks = new LinkedList<>();
        tasks.add(" List of shows ");
        tasks.add("1. Parks & Rec");
        tasks.add("2. The Office");
        tasks.add("3. Naruto");
        tasks.add("removed");
        tasks.addFirst(" First Show");
        tasks.addLast("Last Show");
        tasks.add(1, "Adding at index 1 --");
        
        tasks.remove("removed");

        System.out.println(tasks);
    }
}
