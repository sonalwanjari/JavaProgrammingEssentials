/* Verify Prime Number WITHOUT Function */
package July3;
public class VerifyPrimeNumberWithoutFunction {
// Main method - this is where the execution starts
        public static void main(String[] args) {
            int input = 4; // input value
            boolean checkPrime = true; // Variable to check prime number

            if (input <= 1) { //this condition is always false
                checkPrime = false;
            } else {
                // Now check if the input is divisible by any number from 2 to (int input)-1
                for (int i = 2; i < input; i++) {
                    if (input % i == 0) { // Verifying if its 'divisible' with NO remainder
                        checkPrime = false; //If divisible, it's not a prime number
                        break; // No need to check further if its not prime number
                    }
                }
            }
            // Using ternary operator to display result
            System.out.println(checkPrime ? input + " is a Prime Number." : input + " is NOT a Prime Number."
            );
        }
    }

