package July2;

public class ReverseWFunctn {

    // Method to calculate and return the reverse of a number
    public static int getReverse(int number) {
        int reversed = 0;  // Variable to store the reversed number

        // Loop continues until the number becomes 0
        while (number != 0) {
            int storeVar = number % 10;            // Extract the last digit
            reversed = reversed * 10 + storeVar;   // Append the digit to the reversed number
            number = number / 10;                  // Remove the last digit from the original number
        }

        return reversed;  // Return the final reversed number
    }

    // Main method to run the program
    public static void main(String[] args) {
        // Print the reverse of the given number
        System.out.println("Reversed number is " + getReverse(1239876));
    }
}
