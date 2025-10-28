package DemoAllClass;

import java.util.Arrays;

public class ArrayUtilities {

    void print1DArrayAnonFunction(int [] anArray){

        for (int i=0; i < anArray.length; i++){
            System.out.println(anArray[i]);
        }
    }

    void print2DArrayAnonFunction(int[][] an2DArray){

        for (int i=0; i < an2DArray.length; i++){
            for (int j=0; j< an2DArray[i].length; j++){
                System.out.print(an2DArray[i][j] + " ");
            }
            System.out.println(" ");
        }
    }

    void methodCreation(double[] arr) {

        // Sort the array, predefined
        Arrays.sort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));

        // Get 2nd Min and 2nd Max
        double secondMin = arr[1];
        double secondMax = arr[arr.length - 2];

        System.out.println("2nd Minimum: " + secondMin);
        System.out.println("2nd Maximum: " + secondMax);
    }

    void methodMinMax(char[] arr) {
        char max = arr[0], min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
            if (arr[i] < min) min = arr[i];
        }

        System.out.println("Max : " + max + "\nMin : " + min);
    }

    public  void findAndPrintDuplicates(char[] charArray) {
        System.out.println("Duplicate found: ");
        for (int i = 0; i < charArray.length; i++) {
            // Assume the current character is not yet identified as a duplicate
            for (int j = i + 1; j < charArray.length; j++) {

                if (charArray[i] == charArray[j]) {
                    // Found a duplicate!
                    // Note: This will display the same character multiple times
                    System.out.println(charArray[i]);
                    break;
                }
            }
        }
    }







}
