package TestCodes;

public class Test1 {

    public static void main(String[] args) {
            int number1 = 12321;
            int number2 = 12345;

            int reversedNumber1 = 0;
            int temp1 = number1;

            while (temp1 != 0) {
                int lastDigit = temp1 % 10;
                reversedNumber1 = reversedNumber1 * 10 + lastDigit;
                temp1 = temp1 / 10;
            }

            int reversedNumber2 = 0;
            int temp2 = number2;

            while (temp2 != 0) {
                int lastDigit = temp2 % 10;
                reversedNumber2 = reversedNumber2 * 10 + lastDigit;
                temp2 = temp2 / 10;
            }

            System.out.println("Reversed number1 is: " + reversedNumber1);
            System.out.println("Reversed number2 is: " + reversedNumber2);

            if (number1 == reversedNumber1 && number2 == reversedNumber2) {
                System.out.println("Both numbers are palindromes.");
            } else if (number1 == reversedNumber1) {
                System.out.println("Only number1 is a palindrome.");
            } else if (number2 == reversedNumber2) {
                System.out.println("Only number2 is a palindrome.");
            } else {
                System.out.println("Neither number is a palindrome.");
            }
        }
    }
