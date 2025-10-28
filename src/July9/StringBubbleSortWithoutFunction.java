package July9;

public class StringBubbleSortWithoutFunction {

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
                        //use string1.compareTo(string2)>0 -> It compares string1 to string2 lexicographically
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

public static void main(String[] args) {

    String[] newVar = {"Bat", "Ant", "Dog", "Cat"};
    int l = newVar.length;
    //Calling method
    methodBubbleString(newVar);
    }

}
