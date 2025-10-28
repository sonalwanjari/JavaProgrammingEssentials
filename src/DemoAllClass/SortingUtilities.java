package DemoAllClass;

public class SortingUtilities {

    static void methodCharSort(char[] paramGrades) {

        System.out.println("Unsorted Array");
        //Printing original array
        for (int i = 0; i < paramGrades.length; i++) {
            System.out.print(paramGrades[i] + " ");
        }
        System.out.println();

        //Round 1 : Bubble Sort
        System.out.println("Sorted Array");
        for(int i = 0; i < paramGrades.length; i++){

            // 2nd loop is for iterating each value inside that

            for (int j = 0; j < paramGrades.length-1; j++){ // j can also be written as: j<l-1-i where i=0,1,2,3..

                //comparing the number with adjacent value by IF statement

                if (paramGrades[j] > paramGrades[j+1]){ //this means, value @ j should be greater-then
                    // its adjacent value to perform swapping

                    //Swapping--
                    char temp = paramGrades[j];
                    paramGrades[j] = paramGrades[j+1];
                    paramGrades[j+1] = temp;

                } //loop ends
            }
            //Printing inside the 1st For-Loop

            System.out.print(paramGrades[i] + " ");
        }

    }

    public void methodSort(char[] alpha) {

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

    public static int methodLinear(char[] array, char target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;  // return index if found
            }
//        for(char c:array){
//            if(c == target){
//                return c;
//            }
//
//          }
        }
        return  -1;//if not found
    }

    static void methodBubbleString(String paramArray[ ]) {

        System.out.println("Unsorted String Array");
        //Printing original array
        for (int i = 0; i < paramArray.length; i++) {
            System.out.print(paramArray[i] + " ");
        }
        System.out.println();

        //Round 1 : Bubble Sort
        System.out.println("\n--Sorted String Array--");
        for (int i = 0; i < paramArray.length; i++) {

            // 2nd loop is for iterating each value inside that

            for (int j = 0; j < paramArray.length - 1; j++) { // j can also be written as: j<l-1-i where i=0,1,2,3..

                //comparing the number with adjacent value by IF statement

                if (paramArray[j].compareTo(paramArray[j + 1]) > 0) { // In String, we cannot use >< operator
                    // use string1.compareTo(string2)>0 -> It compares string1 to string2 lexicographically
                    // returns > 0 : Need Swapping | < 0 : No Swapping | = 0 : Equal
                    // Bat > Ant = Swapping | Bat < Dog = No Swapping | Dog > Cat = Swapping
                    // paramArray[j].compareTo(paramArray[j + 1]this means--
                    // value @ j should be greater-then its adjacent value to perform swapping

                    //Swapping--
                    String temp = paramArray[j];
                    paramArray[j] = paramArray[j + 1];
                    paramArray[j + 1] = temp;

                } //loop ends
            }
            //Printing inside the 1st For-Loop

            System.out.print(paramArray[i] + " ");
        }

    }


}
