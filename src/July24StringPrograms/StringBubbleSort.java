package July24StringPrograms;

public class StringBubbleSort {
    public static void main(String[] args) {
        //                  0       1         2         3      4      5          6
        String[] alpha = {"Ajay", "Dahiya", "is", "Educator", "at", "STAD", "Solution"};
        int len = alpha.length;

        for (int i = 0; i < len - 1; i++) {
            for (int j = 0; j < len - 1 - i; j++) {
                if (alpha[j].compareToIgnoreCase(alpha[j + 1]) > 0) {
                    String temp = alpha[j];
                    alpha[j] = alpha[j + 1];
                    alpha[j + 1] = temp;
                }

            }
            System.out.println(alpha[i] + " ");

        }
    }
}
