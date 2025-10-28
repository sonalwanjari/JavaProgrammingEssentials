package DemoAllClass;

public class PatternsUtilities {

    static void getFibonacci(int iteration) {
        int firstNum = 0, secondNum = 1;
// Print first two numbers..
        System.out.print("Fibonacci Series : \n" + firstNum + " " + secondNum + " ");
        // Now a loop to calculate the remaining numbers in the series
//We start the loop from i = 2 because the first two num (0,1) are already printed manually before the loop begins.
        for (int i = 2; i < iteration; i++) {
            int nextNum = firstNum + secondNum; // nextNum = 0 + 1 = 1 ; 1 + 1 = 2 ; 1 + 2 = 3 ; 2 + 3 = 5;
            // Printing next number
            System.out.print(nextNum + " "); // 1 ; 2 ; 3

            // Calculating next number in the series
            firstNum = secondNum; // 0 = 1 ; 1 = 1 ; 1 = 2;
            secondNum = nextNum; // 1 = 1 -> 0, 1, 1 ; 1 = 2; 2 = 3;
        }
    }

    static void getArea(int totalArea) {

        // Outer loop for each row, starting from top to bottom
        for (int i = totalArea; i >= 1; i--) { // It starts from totalArea(5) and decreases i by 1 each time (i--)

            // Inner loop to display stars for current row
            for (int j = 1; j <= i; j++) { // starts from j = 1 and goes up to i, for every row i, it prints i pattern
                System.out.print("-- ");
            }

            // Move to the next line after each row
            System.out.println();
        }
    }


    void getSQArea(int area) {

        // Outer loop handles rows
        for (int i = 1; i <= area; i++) {

            // Inner loop handles columns
            for (int j = 1; j <= area; j++) {
                System.out.print("---- ");
            }

            // Move to next line after each row
            System.out.println();
        }
    }

    static void getRTArea(int totalArea) {

        // Outer loop for each row
        for (int i = 1; i <= totalArea; i++) {

            // Inner loop to display stars in each row
            for (int j = 1; j <= i; j++) {
                System.out.print("!");
            }

            // Move to the next line after printing one row
            System.out.println();
        }
    }

    public static boolean checkPrime(int number) {
        // Numbers less than or equal to 1 will return false
        if (number <= 1) {
            return false;
        }
        // Now check if the input is divisible by any number from 2 to (int number)-1
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {  //  Verifying if its 'divisible' with NO remainder
                return false; // If divisible, it's not a prime number
            }
        }
        return true; //  If loop completes with no divisors found, return true (number is prime)
        // No divisors found, it's prime number
    }
}


