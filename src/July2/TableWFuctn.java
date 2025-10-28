package July2;

public class TableWFuctn {

    static void table(int t){

        for (int i=1; i <= 10; i++){

            System.out.println(t+ " * " +i + " = " +(t*i)); //t * 1 = t*1

        }
    }
    public static void main(String[] args) {
        int t = 4; // assigning value to t = 4
        System.out.println("Table of: " +t); //Print statement "Table of:"
        table(4); // Prints table - 4 * 1 = 4
    }
}
