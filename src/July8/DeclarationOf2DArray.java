package July8;

public class DeclarationOf2DArray {
        public static void main(String[] args) {
            System.out.println("\n2D Array Creation / Declaration / Initialization ");

            // Declaration, no memory allocated yet
            int[][] arrayDeclaration;

            // Creation & Initialization (1: Direct initialization with values)
            // Useful when you know all values beforehand.
            int[][] array1 = {                //      (1)    (2)    (3)
                    {1, 2, 3},                // (1) [0][0] [0][1] [0][2]
                    {4, 5, 6},                // (2) [1][0] [1][1] [1][2]
                    {7, 8, 9},                // (3) [2][0] [2][1] [2][2]
                    {3, 4, 5}                 // (4) [3][0] [3][1] [3][2]
            };
            System.out.println("Array 1:");
            System.out.println("Value at [0][0]: " + array1[0][0]); // Printing 1
            System.out.println("Value at [1][2]: " + array1[1][2]); // Printing 6
            System.out.println("Number of rows: " + array1.length);
            System.out.println("Number of columns in row 0: " + array1[0].length); //[0][0] [0][1] [0][2]
            System.out.println();

            // Creation & Initialization (2: Declare size, then assign values)
            // Useful when we need populate the array with logic later.
            int[][] matrix2 = new int[2][3]; // Creates a 2x3 array (2 rows, 3 columns)
            // Assigning values to array positions
            matrix2[0][0] = 1;
            matrix2[0][1] = 2;
            matrix2[0][2] = 3;
            matrix2[1][0] = 4;
            matrix2[1][1] = 5;
            matrix2[1][2] = 6;
            System.out.println("Array 2: \n (Declare size, then assign values):");
            System.out.println("Element at [0][0]: " + matrix2[0][0]);
            System.out.println("Element at [1][2]: " + matrix2[1][2]);
        }
    }

