package July9;
public class LinearSearchWithFunction {
    public static int methodLinear(char[] array, char target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;  // return index if found
            }
        }
        return -1;  // return -1 if not found
    }
    public static void main(String[] args) {
        char[] alpha = {'A', 'B', 'C', 'D', 'E'};
        char search = 'C';
        int result = methodLinear(alpha, search);

        System.out.print("Array : ");
        for (char ch : alpha) {           //for (datatype variable : arrayName) {}
            System.out.print(ch + " ");
        }
        System.out.println();
        if (result != -1) {
            System.out.println("Character '" + search + "' found at index: " + result);
        } else {
            System.out.println("Character '" + search + "' not found in the array.");
        }
    }
}