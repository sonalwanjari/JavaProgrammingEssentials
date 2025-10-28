package July14;

import java.util.Arrays;

public class WithFuntMergedArrays {

    public static void mergedArray(int[] data1, int data2[], int[] mergeData) {

        for (int i = 0; i < data1.length; i++) {
            mergeData[i] = data1[i]; // assignment
        }

        for (int j = 0; j < data2.length; j++) {
            mergeData[data1.length + j] = data2[j];
        }

        // Sorting the merged array
        Arrays.sort(mergeData);

        System.out.print("Sorted Merged Array: ");
        for (int i = 0; i < mergeData.length; i++) {
            System.out.print(mergeData[i] + " ");
        }
    }

    public static void main(String[] args) {

        int[] data1 = {4, 3, 1, 2}, data2 = {6, 5};

        int[] mergeData = new int[data1.length + data2.length];

        mergedArray(data1, data2, mergeData);

    }
}

