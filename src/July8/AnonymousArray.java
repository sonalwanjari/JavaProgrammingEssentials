package July8;
public class AnonymousArray {
    static void print1DArrayAnonFunction(int [] anArray){

        for (int i=0; i < anArray.length; i++){
            System.out.println(anArray[i]);
        }
    }
    static void print2DArrayAnonFunction(int[][] an2DArray){

        for (int i=0; i < an2DArray.length; i++){
            for (int j=0; j< an2DArray[i].length; j++){
                System.out.print(an2DArray[i][j] + " ");
            }
            System.out.println(" ");
        }
    }


    public static void main(String[] args) {
int[] arr = {10,20,20};
int[][] arr2 = {{01,02,03},{04,05,06}};
        System.out.println("Printing 1D Array");
        print1DArrayAnonFunction(arr);
       // print1DArrayAnonFunction(new int[]{12,34,67});

        System.out.println("Printing 2D Array");
        print2DArrayAnonFunction(arr2);
        // print2DArrayAnonFunction(new int[][]{{20,25,30},{40,78,94}});
    }
}

