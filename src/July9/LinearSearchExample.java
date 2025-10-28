package July9;

public class LinearSearchExample {

    public static void main(String[] args) {
        char[] alpha = {'A', 'B', 'C', 'D', 'E'};

        //the character to search for
        char search = 'D';

        //Print the array
        System.out.print("Array : ");
        for (char ch : alpha) {             //for (datatype variable : arrayName) {}
            System.out.print(ch + " ");
        }
        System.out.println();

        //Initialize index as -1 (meaning 'not found')
        int index = -1;

        // --Perform Linear Search--
        for (int i = 0; i < alpha.length; i++) {
            if (alpha[i] == search) {
                index = i;  // update index when match is found
                break;      // stop search
            }
        }

        //// Output [took an examples from web]

        if (index != -1) {
            System.out.println(" '" + search + "' found at index: " + index); //search = D| index we got from FOR loop
        } else {
            System.out.println(" '" + search + "' not found in the array.");
        }
    }
}
