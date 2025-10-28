// WITH Function

package July3;

public class InvertedTriangleWithFunction {

   static void getArea(int totalArea) {

       // Outer loop for each row, starting from top to bottom
            for (int i = totalArea; i >= 1; i--) { // It starts from totalArea(5) and decreases i by 1 each time (i--)

                // Inner loop to display stars for current row
                for (int j = 1; j <= i; j++) { // starts from j = 1 and goes up to i, for every row i, it prints i pattern
                    System.out.print("-- ");
                }

                // Move to the next line after each row
                System.out.println();
            }
        }

    public static void main(String[] args) {
        getArea(10);
    }
    }



