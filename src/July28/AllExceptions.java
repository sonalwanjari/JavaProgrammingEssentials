package July28;
// try, catch, finally, throw & throws
public class AllExceptions {
    // Method to check a user's address, it throws an Exception if the address is null.

    static void userCart(String getAddr) throws Exception { // <--- THROWS(1)
        // Check if the address is null
        if (getAddr == null) {
            // If the address is null, throw an Exception
            throw new Exception("No Address found");//  <--- THROW(2)
        } else {
            // If the address is not null, print below
            System.out.println("Address available > " + getAddr);
        }
    }

    public static void main(String[] args) {

        // --- 1: Exception handling with a null address ---
        System.out.println("--- Testing with a NULL address ---");
        try {                                                           // <--- TRY(3)
           // String Addr1 = null; // Address is set to null
            userCart(null); // This method call will cause an Exception to be thrown
            // and the next line in this try block will be skipped.

        } catch (Exception e) {                                         // <--- CATCH(4)
            // This block catches the Exception thrown by user cart method (Addr1)
            System.out.println("!!! ERROR !!! : " + e.getMessage()); // displays the message written in throw exception

        } finally {                                                    // <--- FINALLY(5)
            // This 'finally' block always executes after the try/catch, regardless of exception
            System.out.println("Block for Case 1 executed.");
        }

        System.out.println("\n--- Testing with VALID address ---");

        // --- 2: Execution with a valid address ---
        try {
            //String Addr2 = "Dundder Mifflin"; // Address is a present
            userCart("Addr2"); // This call will execute successfully and print the address
        } catch (Exception e) {
            // This catch block would only execute if an unexpected exception occurred, which is not occurring here.
            System.out.println("!! ERROR !! : " + e.getMessage());
        } finally {
            // This 'finally' block always executes after the try/catch, regardless of success/failure
            System.out.println("Block for Case 2 executed.");
        }
    }
}
