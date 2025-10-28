package DemoAllClass;

public class LoopsUtilities {

    static int getFacto(int factorialOf, int storeFactor){

        for(int i = 1; i <= factorialOf; i++) {
            /*
           "factorialOf" denotes the number for which we want the factorial.
           "storeFactor" stores the resulting factorial value.
        */
            storeFactor = storeFactor * i; //storeFactor *= i
        }
        return storeFactor;
    }

    static boolean checkPalindrome(int num) {
        int original = num;
        int reverse = 0;

        while (num != 0) {
            int store = num % 10;
            reverse = reverse * 10 + store;
            num /= 10;
        }
        return original == reverse;
    }

    public int getReverse(int number) {
        int reversed = 0;  // Variable to store the reversed number

        // Loop continues until the number becomes 0
        while (number != 0) {
            int storeVar = number % 10;            // Extract the last digit
            reversed = reversed * 10 + storeVar;   // Append the digit to the reversed number
            number = number / 10;                  // Remove the last digit from the original number
        }

        return reversed;  // Return the final reversed number
    }

    public void table(int t){

        for (int i=1; i <= 10; i++){

            System.out.println(t+ " * " +i + " = " +(t*i)); //t * 1 = t*1

        }
    }

}
