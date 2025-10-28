package TestCodes;

public class Printing2DArray {

public static void printArrayF(int[][] array1) {
    System.out.println("Printing Arrays");

    for (int i = 0; i < array1.length; i++) {

        for (int j = 0; j < array1[i].length; j++) {
            System.out.print(array1[i][j] + " ");
        }
        System.out.println(" Moving next line ");

    }
}

public static void main(String[] args) {
    int[][] arr = {{30, 20, 40, 80, 23, 56}, {45, 26, 57, 90, 26, 57, 38}, {30, 20, 40, 80, 23, 56}, {45, 26, 57, 90, 26, 57, 38}, {30, 20, 40, 80, 23, 56}, {45, 26, 57, 90, 26, 57, 38}};
    printArrayF(arr);
}
}

