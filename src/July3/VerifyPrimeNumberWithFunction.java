/* Verify Prime Number with Function -
We use the modulo operator % to check if any number from 2 to input-1
divides the input variable exactly (i.e., remainder is 0).If such a number exists, the input is not a prime number*/
package July3;
public class VerifyPrimeNumberWithFunction {
    // Function 'checkPrime' to verify if a number is prime or not...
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
        // Calling the function in main method - this is where the execution starts
        public static void main(String[] args) {
            // Print the result directly using ternary
            int inputValue = 7; // Now, store the input in a variable to use in the display statement
            System.out.print(checkPrime(inputValue)? inputValue +" is a Prime Number." : inputValue + " is NOT a Prime Number."
            );
        }
    }


