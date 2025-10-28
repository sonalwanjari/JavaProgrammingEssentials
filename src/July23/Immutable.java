package July23;

public class Immutable {
        public static void main(String[] args) {
            String name = "Sonal";

            name.concat(" Wanjari"); // this doesn't change name.. no concat

            System.out.println("\nOriginal: " + name); // Output: Sonal
// Because concat() returns a new string
// The original name is still pointing to "Sonal"

         ////String fullname = name.concat(" Wanjari ");

            name = name.concat(" Wanjari ");

            System.out.println("\nAfter concat : "+name);
// Here, we store the result of concat() back to the variable name.
// A new string is created and assigned.

        }
    }