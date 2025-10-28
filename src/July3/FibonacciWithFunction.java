/* Fibonacci Series WITHOUT Function */
// Fibonacci Series - 0 1 1 2 3 5 8..
package July3;

public class FibonacciWithFunction {
     static void getFibonacci(int iteration) {
         int firstNum = 0, secondNum = 1;
// Print first two numbers..
            System.out.print("Fibonacci Series : \n" + firstNum + " " + secondNum + " " );
            // Now a loop to calculate the remaining numbers in the series
//We start the loop from i = 2 because the first two num (0,1) are already printed manually before the loop begins.
            for (int i = 2 ; i < iteration; i++) {
                int nextNum = firstNum + secondNum; // nextNum = 0 + 1 = 1 ; 1 + 1 = 2 ; 1 + 2 = 3 ; 2 + 3 = 5;
                // Printing next number
                System.out.print(nextNum + " "); // 1 ; 2 ; 3

                // Calculating next number in the series
                firstNum = secondNum; // 0 = 1 ; 1 = 1 ; 1 = 2;
                secondNum = nextNum; // 1 = 1 -> 0, 1, 1 ; 1 = 2; 2 = 3;
            }
     }
        // Calling main method
        public static void main(String[] args) {
            getFibonacci(7);
        }
    }

