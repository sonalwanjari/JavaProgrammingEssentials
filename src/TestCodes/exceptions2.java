package TestCodes;

public class exceptions2 {

        public static void main(String[] args) {

            // Step 1: Floating-point division (No exception will be thrown)
            double x = 10.0 / 0.0;  // ➜ Infinity
            double y = 0.0 / 0.0;   // ➜ NaN (Not a Number)

            // Step 2: Result of Infinity / NaN
            double result = x / y;  // ➜ NaN

            System.out.println("x = 10.0 / 0.0 ➜ " + x);
            System.out.println("y = 0.0 / 0.0 ➜ " + y);
            System.out.println("x / y ➜ " + result);

            // Step 3: Detecting Infinity and NaN
            if (Double.isNaN(result)) {
                System.out.println("Result is NaN (Not a Number)");
            } else if (Double.isInfinite(result)) {
                System.out.println("Result is Infinite");
            } else {
                System.out.println("Valid numeric result: " + result);
            }

            // Step 4: Show that no exception is thrown in any case
            System.out.println("Program completed without any runtime exception.");
        }
    }
