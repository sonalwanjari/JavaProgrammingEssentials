package TestCodes;
public class PrimeNumberGame {
    public static void main(String[] args) {
            int number = 29; // Change this number to test others
            boolean isPrime = true;

            System.out.println("Checking if " + number + " is a prime number...\n");

            if (number <= 1) {
                System.out.println("❌ " + number + " is NOT a prime number (prime numbers are > 1).");
                return;
            }

            // Check divisibility from 2 to number-1
            for (int i = 2; i < number; i++) {
                System.out.print(number + " ÷ " + i + " = " + (number / i));

                if (number % i == 0) {
                    System.out.println(" → remainder 0 ❌ (Divisible)");
                    isPrime = false;
                    break;
                } else {
                    System.out.println(" → remainder " + (number % i) + " ✅");
                }
            }

            // Final decision
            if (isPrime) {
                System.out.println("\n✅ " + number + " is a PRIME number! (No divisors found)");
            } else {
                System.out.println("\n❌ " + number + " is NOT a prime number.");
            }
        }
    }
