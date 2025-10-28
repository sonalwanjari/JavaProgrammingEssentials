package July25;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Exceptions {
    static class CheckedExceptions {
        public static void main(String[] args) {
            try {
                FileReader test = new FileReader("Name.txt");
            } catch (FileNotFoundException e) {
                System.out.println("File not found");
            }
        }
    }
}

class UncheckedException {
    public static void main(String[] args) {
        int a = 20, b = 0; String s = "r", s1 = null;
        int[] arr = {1, 2, 3, 4, 5}; int check = 0000;
        try {
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException : Cant divide by zero");
        }

        try {
            int s1Len = s1.length();
            System.out.println(s1Len);
        } catch (NullPointerException e) {
            System.out.println("NullPointerException : <-String is empty");
        }

        try {
            check = arr[9];
            System.out.println(check); //
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException : " + check);
        } finally {
            System.out.println("End of Exceptions");
        }
    }
}