package July8;

public class JaggedArray {
    public static void main(String[] args) {

        // Declare a 2D array with a fixed number of rows[3], but unspecified column sizes[]
        // This is jagged Array
        int[][] jaggedArray = new int[3][]; // 3 rows, but column sizes not given

        // Now, initialize each row with a different number of columns
        jaggedArray[0] = new int[3]; // First row will have 4 columns
        jaggedArray[1] = new int[2]; // Second row will have 2 columns
        jaggedArray[2] = new int[1]; // Third row will have 5 columns

        //Assign values to the elements
        // Row 0 [3][3]
        jaggedArray[0][0] = 10;
        jaggedArray[0][1] = 20;
        jaggedArray[0][2] = 30;

        // Row 1 [3][2]
        jaggedArray[1][0] = 50;
        jaggedArray[1][1] = 60;

        // Row 2 [3][1]
        jaggedArray[2][0] = 70;


        // Printing the jagged array
        System.out.println("Printing the Jagged Array:");

        for (int i = 0; i < jaggedArray.length; i++) {

            for (int j = 0; j < jaggedArray[i].length; j++) {

                System.out.print(jaggedArray[i][j] + " ");
            }
            System.out.println();
        }
    }
}

