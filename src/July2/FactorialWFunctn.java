package July2;

public class FactorialWFunctn {

    static int getFacto(int factorialOf, int storeFactor){

        for(int i = 1; i <= factorialOf; i++) {
            /*
           "factorialOf" denotes the number for which we want the factorial.
           "storeFactor" stores the resulting factorial value.
        */
            storeFactor = storeFactor * i; //storeFactor *= i
        }
        return storeFactor;
    }

    public static void main(String[] args) {

        System.out.println("Factorial of 9 is " +getFacto(9,1));

        }
}

