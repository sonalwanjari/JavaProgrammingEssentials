package July10;

public class ArrayMinMaxWithFunct {

    // Function to find max and min characters
    static void methodMinMax(char[] arr) {
        char max = arr[0], min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
            if (arr[i] < min) min = arr[i];
        }

        System.out.println("Max : " + max + "\nMin : " + min);
    }

    public static void main(String[] args) {
        char[] arr = {'B', 'K', 'L', 'O', 'P'};

        methodMinMax(arr); // call once with the full array

    }
}
