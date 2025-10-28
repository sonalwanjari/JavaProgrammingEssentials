package July2;

public class PalindromeWOFunctn {

    public static void main(String[] args) {
        int number1 = 12321;
        int reversedNumber = 0;
        int temp = number1;

        while (temp != 0) {
            int lastDigit = temp % 10; // 12321 mod 10
            reversedNumber = reversedNumber * 10 + lastDigit;  //0+1
            temp = temp / 10; // 12321/10 = 1232.1
        }

        if (number1 == reversedNumber) {
            System.out.println(number1 + " is a palindrome.");
        } else {
            System.out.println(number1 + " is not a palindrome.");

        }
    }
}
