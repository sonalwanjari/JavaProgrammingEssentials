package July24StringPrograms;
public class StringLinearSearch{

    public static void main(String[] args) {
        //                  0       1       2       3       4     5     6       7
        String[] alpha = {"Ajay", "Dahiya", "is", "Educator", "at", "STAD", "Solution"};

        //the character to search for
        String search;
        search = "Dahiya";

        //Print the array
        System.out.print("Array : ");
        for (String st : alpha) {             //for (datatype variable : arrayName) {}
            System.out.print(st + " ");
        }
        System.out.println();

        //Initialize index as -1 (meaning 'not found')
        int index = -1;

        // --Perform Linear Search--
        for (int i = 0; i < alpha.length; i++) {
            if (alpha[i].equalsIgnoreCase(search)) {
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
