package TestCodes;

public class TwoMissingNumbers {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 6}; // Full range should be from 1 to 6
        // Missing numbers are: 3 and 5

        int n = 6; // We expect numbers from 1 to 6

        findMissingNumbers(arr, n);
    }

    static void findMissingNumbers(int[] arr, int n) {
        // Step 1: Calculate total sum from 1 to n
        // Formula: n * (n + 1) / 2
        // 1 + 2 + 3 + 4 + 5 + 6 = 21
        int totalSum = n * (n + 1) / 2; // 6 * 7 / 2 = 21

        // Step 2: Calculate actual sum of elements in the array
        // Array is {1, 2, 4, 6}
        // Actual sum = 1 + 2 + 4 + 6 = 13
        int actualSum = 0;
        for (int i = 0; i < arr.length; i++) {
            actualSum += arr[i];
        }

        // Step 3: Find sum of the two missing numbers
        // Missing numbers are 3 and 5 → sumMissing = 3 + 5 = 8
        int sumMissing = totalSum - actualSum; // 21 - 13 = 8

        // Step 4: Divide the missing numbers into two groups using a pivot
        // Take pivot as average: 8 / 2 = 4
        // Group 1: 1 to 4 (could contain 3)
        // Group 2: 5 to 6 (could contain 5)
        int pivot = sumMissing / 2;

        // Step 5: Calculate total sum of numbers from 1 to pivot (1 to 4)
        // 1 + 2 + 3 + 4 = 10
        int totalLeft = pivot * (pivot + 1) / 2; // 4 * 5 / 2 = 10

        // Step 6: Find actual sum of array elements <= pivot (1 to 4)
        // From array {1, 2, 4, 6}, only 1, 2, 4 are <= 4 → sum = 1 + 2 + 4 = 7
        int actualLeft = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] <= pivot) {
                actualLeft += arr[i];
            }
        }

        // Step 7: First missing number is in Group 1 (1 to 4)
        // totalLeft - actualLeft = 10 - 7 = 3
        int firstMissing = totalLeft - actualLeft;

        // Step 8: Second missing number is sumMissing - firstMissing
        // 8 - 3 = 5
        int secondMissing = sumMissing - firstMissing;

        // Step 9: Print result
        System.out.println("Missing numbers are: " + firstMissing + " and " + secondMissing);
    }
}
