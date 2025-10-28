//WITH FUNCTION

package July3;

public class RightTriangleWithFunction {

     static void getRTArea(int totalArea) {

        // Outer loop for each row
        for (int i = 1; i <= totalArea; i++) {

            // Inner loop to display stars in each row
            for (int j = 1; j <= i; j++) {
                System.out.print("RT ");
            }

            // Move to the next line after printing one row
            System.out.println();
        }
    }

    public static void main(String[] args) {
        getRTArea(8);
    }
}
