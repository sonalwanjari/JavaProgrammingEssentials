package TestCodes;

import java.util.Scanner;

public class SortingGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char choice;

        while (true) {
            System.out.print("\nEnter a number: ");
            int n = scanner.nextInt();

            int[] arr = new int[n];

            System.out.println("Enter " + n + " numbers:");
            for (int i = 0; i < n; i++) {
                arr[i] = scanner.nextInt();
            }

            System.out.println("\nChoose sorting algorithm:");
            System.out.println("Q - Quick Sort");
            System.out.println("B - Bubble Sort");
            System.out.println("E - Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.next().trim().toUpperCase().charAt(0);

            int[] arrCopy = arr.clone(); // To preserve original input

            switch (choice) {
                case 'Q':
                    System.out.println("\nYou chose Quick Sort:");
                    quickSort(arrCopy, 0, arrCopy.length - 1);
                    printArray(arrCopy);
                    break;

                case 'B':
                    System.out.println("\nYou chose Bubble Sort:");
                    bubbleSort(arrCopy);
                    printArray(arrCopy);
                    break;

                case 'E':
                    System.out.println("Exiting the Sorting Game. Thank you for playing!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // ----------------- Sorting Methods -----------------

    // Quick Sort Algorithm
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                // Swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Final pivot swap
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    // Bubble Sort Algorithm
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap arr[j] and arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            // If no two elements were swapped in inner loop, stop
            if (!swapped) break;
        }
    }

    // Print Array
    public static void printArray(int[] arr) {
        System.out.print("Sorted Array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
