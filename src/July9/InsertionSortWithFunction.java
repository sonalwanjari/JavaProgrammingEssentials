package July9;

public class InsertionSortWithFunction {

        public static void methodSort(char[] alpha) {

            //Printing array before Sorting--
            System.out.println("Un-sorted Array");
            for (int i = 0; i < alpha.length; i++) {
                System.out.print(alpha[i]+" ");
            }
            System.out.println();

            //INSERTION SORT
            System.out.println("Sorting Array using Insertion sort");
            for (int i = 1; i < alpha.length; i++) {

                //key = value at index i(1) i.e T & next key will be 'C' & 'R'
                int findKey = alpha[i];

                //comparing with elements to the left of the current index
                int j = i - 1;

                //Shift elements greater than key to the right
                while (j >= 0 && alpha[j] > findKey) { //while(condition){...}iteration --/++
                    alpha[j + 1] = alpha[j];  // Shift element to the right
                    j--; //to the left
                }
                //insert the key at its correct position
                alpha[j + 1] = (char) findKey; // alpha[j+1] = 'T'
            }

            //Print the sorted array
            for (int i = 0; i < alpha.length; i++) {
                System.out.print(alpha[i] + " ");
            }
        }

    public static void main(String[] args) {
        char[] newVar = {'V', 'T', 'C', 'R'};
        methodSort(newVar);
    }

}