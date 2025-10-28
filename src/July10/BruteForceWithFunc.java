package July10;
public class BruteForceWithFunc {
    public static void findAndPrintDuplicates(char[] charArray) {
        System.out.println("Duplicate found: ");
        for (int i = 0; i < charArray.length; i++) {
            // Assume the current character is not yet identified as a duplicate
            for (int j = i + 1; j < charArray.length; j++) {

                if (charArray[i] == charArray[j]) {
                    // Found a duplicate!
                    // Note: This will display the same character multiple times
                    System.out.println(charArray[i]);
                    break;
                }
            }
        }
    }
    public static void main(String[] args) {
        System.out.println(" Output 1");
        char[] array1 = { 'a', 'b', 'c', 'd', 'a', 'e', 'c' };
        findAndPrintDuplicates(array1);

        System.out.println("\nOutput 2");
        char[] array2 = {'p', 'p', 'q', 'r', 'p','q' };
        findAndPrintDuplicates(array2);

//        System.out.println("\n--- Array 3 ---");
//        char[] array3 = { 'p', 'p', 'q', 'r', 'p' };
//        findAndPrintDuplicates(array3);
//        // Expected output:
//        // Duplicate found: p
//        // Duplicate found: p (the first 'p' compared with the third 'p')
//        // Duplicate found: p (the second 'p' compared with the third 'p')
//
//
//        System.out.println("\n--- Array 4 ---");
//        char[] array4 = { 'k', 'k' };
//        findAndPrintDuplicates(array4);
//        // Expected output:
//        // Duplicate found: k
//
//        System.out.println("\n--- Array 5 ---");
//        char[] array5 = {};
//        findAndPrintDuplicates(array5);
//        // Expected output: No duplicates possible or array is empty/null.
//
//        System.out.println("\n--- Array 6 ---");
//        char[] array6 = {'a'};
//        findAndPrintDuplicates(array6);
//        // Expected output: No duplicates possible or array is empty/null.
    }
}
