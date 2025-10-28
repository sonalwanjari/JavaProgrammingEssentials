package July9;

public class CharBubbleSortWithFunction {

    public static void main(String[] args) {

        char[] grades = {'B', 'A', 'D', 'C'};
        int l = grades.length;

        System.out.println("Unsorted Array");
        //Printing original array
        for (int i = 0; i < grades.length; i++) {
            System.out.print(grades[i] + " ");
        }
        System.out.println();

        //Round 1 : Bubble Sort
        System.out.println("Sorted Array");
        for(int i = 0; i < grades.length; i++){

            // 2nd loop is for iterating each value inside that

            for (int j=0; j < l-1; j++){ // j can also be written as: j<l-1-i where i=0,1,2,3..

                //comparing the number with adjacent value by IF statement

                if (grades [j] > grades[j+1]){ //this means, value @ j should be greater-then
                    // its adjacent value to perform swapping

                    //Swapping--
                    char temp = grades[j];
                    grades[j] = grades[j+1];
                    grades[j+1] = temp;

                } //loop ends
            }
            //Printing inside the 1st For-Loop

            System.out.print(grades[i] + " ");
        }

    }
}
