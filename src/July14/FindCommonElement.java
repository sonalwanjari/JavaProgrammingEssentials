//WITHOUT FUNCTION
package July14;

public class FindCommonElement {
    public static void main(String[] args) {

      int[] data1 = {9,8,7,6}, data2 = {5,6,7,8};
        //String[] data1 = {"Jim","Pam", "Mike", "Dwight", "Andy"}, data2 = {"Leslie", "Andy", "April", "Ben", "Ron", "Ann"};


        for (int i = 0; i< data1.length;i++){

            for (int j = 0; j < data2.length; j++){

                if (data1[i]==(data2[j])){ // value to value comparison bcz its in a condition - IF
                    // Outer loop starts first and increments only when the inner loop completes iteration on all values
                    System.out.println("Common Element : " +data1[i] + " found at index " + i + " in data1 and index " + j + " in data2");
                }
            }

        }
    }
}
