package July7;

public class RetrieveArrayWithLoop {
    public static void main(String[] args) {

        // Step 1: Create and initialize an array of country names
        // Arrays are zero-indexed, so India = index 0, USA = index 1, and so on.
        String[] country = {"India", "USA", "Canada", "Japan"};

        // Step 2: Retrieve array elements using a traditional for loop
        System.out.println("Retrieve Array list using For Loop:");
        // This loop gives us access to both index and value
        for (int i = 0; i < country.length; i++) {
            System.out.println("Country at index " + i + ": " + country[i]);
        }

        // Step 3: Retrieve array elements using a for-each loop (enhanced loop)
        System.out.println("\nRetrieve Array list using for-each loop");
        // In a for-each loop, we don’t deal with the index — it just gives each element directly
        for (String check : country) { // Syntax: for (DataType variable : arrayName)
            System.out.println("Country counter : " + check); // Prints each country
        }


        /* HERE I AM TRYING TO DELETE THE INDEX VALUE OF ARRAY,
        I DO HAVE A SEPARATE PROGRAM FOR THE SAME*/

        // Step 4: Let's delete "USA" from the array (which is at index 1)
        System.out.println("\nDeleting USA");

        // We shift the values after index 1 to the left
        // So Canada (index 2) replaces USA (index 1), and Japan (index 3) replaces Canada
        for (int i = 1; i < country.length - 1; i++) {
            country[i] = country[i + 1]; // Shift the element to the left
        }

        // Step 5: Since we "deleted" one item logically, we reduce the count
        // Note: Arrays in Java are fixed size, so we can’t shrink the actual array,
        // but we can control how many elements to display by adjusting a variable
        int countrySize = country.length;
        countrySize--; // Now we only want to display up to index 2 (3 items)

        // Step 6: Print the updated country list after deletion
        System.out.println("-> New Country List post deletion");
        for (int i = 0; i < countrySize; i++) {
            System.out.println(country[i]);
        }
    }
}
