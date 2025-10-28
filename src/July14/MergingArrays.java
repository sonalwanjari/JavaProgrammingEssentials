package July14;

import java.util.Arrays;

public class MergingArrays {
    public static void main(String[] args) {

        int[] data1 = {4, 3, 1, 2}, data2 = {6, 5};

        int[] mergeData = new int[data1.length + data2.length]; // size = 6

        for (int i = 0; i < data1.length; i++) mergeData[i] = data1[i];

        for (int j = 0; j < data2.length; j++) {
            //Left side index               Right side value
            // value hamesha right side se left side assign hoti hai

            mergeData[data1.length + j] = data2[j];// With offset (starts at index 4 = data1.length = 4 + j[i]=0)
        }

        // Sorting the merged array
        Arrays.sort(mergeData);

        System.out.print("Sorted Merged Array: ");
        for (int i = 0; i < mergeData.length; i++) {
            System.out.print(mergeData[i] + " ");
        }
    }
}
