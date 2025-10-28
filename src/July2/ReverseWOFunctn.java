package July2;

public class ReverseWOFunctn {

    public static void main(String[] args) {

        int number = 1234;
        int reverse = 0;

        while(number != 0){
            int storeVar = number % 10;    // Extract the last digit
            reverse = reverse * 10 + storeVar;  // Append the digit to the reversed number
            number = number /10;          // Remove the last digit from the original number
        }
        System.out.println("Reverse number " +reverse);


    }
}
