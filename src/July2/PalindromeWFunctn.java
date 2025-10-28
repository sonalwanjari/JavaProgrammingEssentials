package July2;

public class PalindromeWFunctn {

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

    public static void main(String[] args) {
        int value = 8998;
        int value2 = 86678;
        System.out.println(value + " is " +checkPalindrome(value));
        System.out.println(value2 + " is " +checkPalindrome(value2));
    }
}
