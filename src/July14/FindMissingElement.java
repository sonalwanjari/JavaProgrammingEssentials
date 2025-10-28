package July14;

import java.util.Arrays;

public class FindMissingElement {

    public static void main(String[] args) {

        int[] data = {1,3,4,5,6,7}; //2

        int n = data.length+1;

        int expTotal = n * (n + 1)/2;

        System.out.println(Arrays.toString(data));

        int sum = 0;

        //int sum2 = expTotal-sum;

        for (int i = 0; i < data.length; i++)
        {
            sum = sum + data[i];
        }
        System.out.println("Missing element is " +(expTotal-sum));


    }
}
