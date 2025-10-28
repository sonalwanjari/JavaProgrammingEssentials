package July8;

public class CallFunction {
    public static void main(String[] args) {
            System.out.println("Create Functions for Printing and Calling Them");

            // Calling 1D Array Printing Function
            // Calling print1DArray (without using an anonymous array)
            int[] oneDimArray = {100, 200, 300, 400};
            System.out.println(" Printing 1 D Array");
            print1DArray(oneDimArray);

            // Calling print1DArray (using an anonymous array)
            // The array {5, 10, 15} is created directly inside the method call.
            System.out.println("\n Printing 1 D Array with an anonymous array:");
            print1DArray(new int[]{5, 10, 15});

            //  Calling 2D Array Printing Function
            // Calling print2DArray (without using an anonymous array)
            int[][] twoDimArray = {
                    {1, 2, 3},
                    {4, 5, 9},
                    {6, 7, 8}
            };
            System.out.println("\n Printing 1 D Array");
            print2DArray(twoDimArray);

            // Calling print2DArray (using an anonymous array)
            System.out.println("\nPrinting 2 D Array with an anonymous array");
            print2DArray(new int[][]{
                    {11, 22},
                    {33, 44, 55}
            });
        }

        public static void print1DArray(int[] arr) {

            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i]);
            }
            System.out.println(" ");
        }

        public static void print2DArray(int[][] arr) {
            System.out.println(" ");
            for (int i = 0; i < arr.length; i++) {// Loop through rows
                System.out.println("{ ");
                for (int j = 0; j < arr[i].length; j++) { // Loop through columns of current row
                    System.out.print(arr[i][j]);
                }
                System.out.println(" ");
            }
            System.out.println(" }");
        }
    }
