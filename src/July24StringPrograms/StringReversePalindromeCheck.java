package July24StringPrograms;
public class StringReversePalindromeCheck {

    public static void main(String[] args) {
        // index value 0123456
        String str1 = "Racecar"; // length 6
        int strLen = str1.length();
        String rev = "";

        //charAt i =
        for (int i = strLen-1; i >=0 ; i--){  // string length -> 6, 6-1 = 5 is the index size
          rev = rev+str1.charAt(i); // from the string it will extract the char which is there
            // inside the i'th position and add that value to rev var

        }
        System.out.println(rev);

        if (str1.equalsIgnoreCase(rev)) {
            System.out.println("Palindrome");
        }
            else System.out.println("Not palindrome");
        }
    }

