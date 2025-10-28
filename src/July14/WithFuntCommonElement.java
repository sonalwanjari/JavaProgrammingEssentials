package July14;

public class WithFuntCommonElement {
    public static void findCommonethod(int[] data1, int[] data2) {
        for (int i = 0; i < data1.length; i++) {

            for (int j = 0; j < data2.length; j++) {

                if (data2[j] == (data1[i])) {
                    System.out.println(data1[i] +
                            " found at index " + i +
                            " in data1 and index " + j + " in data2");
                }
            }

        }
    }

    public static void main(String[] args) {

        int[] data1 = {9,8,7,6}, data2 = {5,6,7,8};
        //String[] data1 = {"Jim","Pam", "Mike", "Dwight", "Andy"}, data2 = {"Leslie", "Andy", "April", "Ben", "Ron", "Ann"};
        //findCommonethod(new int[]{9,8,7,6}, new int[]{5,6,7,8});
        findCommonethod(data1,data2);
    }
}
