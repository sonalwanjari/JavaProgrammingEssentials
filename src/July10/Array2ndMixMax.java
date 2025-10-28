package July10;

import java.util.Arrays;

public class Array2ndMixMax {

        public static void main(String[] args) {
            int[] arr = {5, 129, 898, 3, 20, 15};

            // Sort the array, predefined
            Arrays.sort(arr);

            System.out.println("Sorted array: " + Arrays.toString(arr));

            // Get 2nd Min and 2nd Max
            int secondMin = arr[1];
            int secondMax = arr[arr.length - 2];

            System.out.println("2nd Minimum: " + secondMin);
            System.out.println("2nd Maximum: " + secondMax);
        }
    }

