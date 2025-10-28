package July10;

public class FindDuplicateViaBruteForce {

    public static void main(String[] args) {

        char[] array1 = {'a', 'b', 'c', 'd', 'a', 'e', 'c'};
        char[] array2 = {'p', 'p', 'q', 'r', 'p', 'q'};

        System.out.println("Duplicates in array1:");
        for (int i = 0; i < array1.length; i++) {
            for (int j = i + 1; j < array1.length; j++) {
                if (array1[i] == array1[j]) {
                    System.out.println(array1[i]);
                    break;
                }
            }
        }
        System.out.println("Duplicates in array2:");
        for (int i = 0; i < array2.length; i++) {
            for (int j = i + 1; j < array2.length; j++) {
                if (array2[i] == array2[j]) {
                    System.out.println(array2[i]);
                    break;
                }
            }
        }
    }
}
