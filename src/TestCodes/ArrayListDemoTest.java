package TestCodes;
import java.util.ArrayList;

public class ArrayListDemoTest {
    public static void main(String[] args) {

        // Creating an ArrayList to store names of friends
        ArrayList<String> friendsList = new ArrayList<>();

        // 1. add() → add individual names to the list
        friendsList.add("Sonal");
        friendsList.add("Riya");
        friendsList.add("Aman");

        // Creating another list to simulate a new group of friends
        ArrayList<String> newFriends = new ArrayList<>();
        newFriends.add("Nitin");
        newFriends.add("Priya");

        // 2. addAll() → add the entire 'newFriends' list into 'friendsList'
        friendsList.addAll(newFriends); // Now list has: Sonal, Riya, Aman, Nitin, Priya

        // 3. contains() → check if a name exists in the list
        System.out.println("Is Riya in the list? " + friendsList.contains("Riya")); // true

        // 4. remove() → remove a specific name
        friendsList.remove("Aman"); // Aman will be deleted from the list

        // 5. size() → how many names are there right now?
        System.out.println("Total Friends: " + friendsList.size()); // should print total count

        // 6. removeAll() → remove all names from 'newFriends' list
        friendsList.removeAll(newFriends); // removes Nitin and Priya

        // Final output after all operations
        System.out.println("Final List: " + friendsList); // should show [Sonal, Riya]
    }
}
