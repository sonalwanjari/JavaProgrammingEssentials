package July10;

import java.util.Arrays;

public class Array2ndMixMaxWithFunct {

    public static void methodCreation(double[] arr) {

        // Sort the array, predefined
        Arrays.sort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));

        // Get 2nd Min and 2nd Max
        double secondMin = arr[1];
        double secondMax = arr[arr.length - 2];

        System.out.println("2nd Minimum: " + secondMin);
        System.out.println("2nd Maximum: " + secondMax);
    }

    public static void main(String[] args) {
        double[] arr = {5.11, 5.10, -6.1, -12.9,0.3, 0.20, 9.15};
        methodCreation(arr);
    }
}

