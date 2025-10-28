package July8;
public class Print2DArrayUsingLoop {
        public static void main(String[] args) {

            System.out.println("\n2 D Array Printing using both loops");

            int[][] data = {{10, 11}, {20, 21}, {30, 31}}; //2D Array [3][2]

            System.out.println("\nPrinting using For Loops:");
            // Outer loop for rows, inner loop for columns
            for (int i = 0; i < data.length; i++) { // 'data.length' is the number of rows
                for (int j = 0; j < data[i].length; j++) { // 'data[i].length' is the number of columns in current row
                    System.out.print(data[i][j] + " "); //
                }
                System.out.println();
            }

            System.out.println("\n\n\n\n\nPrinting using For-Each Loops :");
            // Outer loop
            for (int[] row : data) {
                // Inner loop
                for (int element : row) {
                    System.out.print(element + " ");
                }
                System.out.println();
            }
        }
    }