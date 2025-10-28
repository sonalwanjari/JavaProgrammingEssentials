package July14;

import java.util.Arrays;

public class WithFuntMissingElement {

    public void missingElem(int[] data, long expectedTotal) {
        long sum = 0;
        for (int i = 0; i < data.length; i++) {
            sum = sum + data[i];
        }

        System.out.println("Missing element: " + (expectedTotal-sum));    }

    public static void main(String[] args) {
        int[] data = {1, 2, 3, 4, 6};
        long n = data.length + 1;
        long expectedTotal = (long) n * (n + 1) / 2;
        System.out.println("Array data: " + Arrays.toString(data));
        WithFuntMissingElement callMethod = new WithFuntMissingElement();
        callMethod.missingElem(data,expectedTotal);
    }
}

