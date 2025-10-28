package July7;

public class DeleteArrayExample {
    public static void main(String[] args) {
        int[] listOfNumbers = {10, 20, 30, 40, 50};
        //int indexToDelete = 2;
        for (int i = 2; i < listOfNumbers.length -1; i++) {
            listOfNumbers[i] = listOfNumbers[i + 1];
        }
        int sizeOfArray = listOfNumbers.length;
        sizeOfArray--; // if we don't write this program will display 10 20 40 50 50,
        // so its essential to display this to reduce size of array.


        for (int i = 0; i < sizeOfArray; i++) {
            System.out.print(listOfNumbers[i] + " ");

        }
    }
}

