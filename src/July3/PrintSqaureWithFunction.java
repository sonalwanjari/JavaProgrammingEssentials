// WITH Function

package July3;

public class PrintSqaureWithFunction {
     static void getSQArea(int area) {

         // Outer loop handles rows
        for (int i = 1; i <= area; i++) {

            // Inner loop handles columns
            for (int j = 1; j <= area; j++) {
                System.out.print("sonal ");
            }

            // Move to next line after each row
            System.out.println();
        }
    }

    public static void main(String[] args) {
        getSQArea(4);
    }

}







