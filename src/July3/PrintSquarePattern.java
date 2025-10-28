package July3;

public class PrintSquarePattern {

    public static void main(String[] args) {
        int area = 5;

        // Outer loop handles rows
        for (int i = 1; i <= area; i++) {

            // Inner loop handles columns
            for (int j = 1; j <= area; j++) {
                System.out.print("[*] ");
            }

            // Move to next line after each row
            System.out.println();
        }
    }

}
