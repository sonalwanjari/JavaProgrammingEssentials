package July10;

public class July14 {
    public static void main(String[] args) {


        int a[] = {1,2,3,4};

        int sum1 = 0;

        for (int i =0; i< a.length;i++)
        {
            sum1=sum1+a[i];
        }
        System.out.println(sum1);

        int sum2 = 0;

        for (int j=1; j<a.length;j++){
            sum2 = sum2+j;
        }
        System.out.println(sum2); // Range of elements

        System.out.println(sum2-sum1);
    }

}
