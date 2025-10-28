package July9;

public class CharBubbleSortWithoutFunction {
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

    public static void main(String[] args) {
        char[] newVar = {'B', 'A', 'D', 'C'};

        //Calling the method
        methodCharSort(newVar);
    }
    }

