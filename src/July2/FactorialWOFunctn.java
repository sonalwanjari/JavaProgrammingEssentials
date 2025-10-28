package July2;

public class FactorialWOFunctn {

    public static void main(String[] args) {
        int storeFact = 1;  //"storeFact" stores the resulting factorial value.
        int factorialOf = 6; // "factorialOf" denotes the number for which we want the factorial.


        for (int i = 1; i <= factorialOf; i++){
            storeFact = storeFact * i;
        }
        System.out.println("Factorial of " + factorialOf +  " is " +storeFact);
    }
}
