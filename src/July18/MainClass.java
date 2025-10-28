package July18;

public class MainClass {
    public static void main(String[] args) {

        System.out.println("----------- Method Overloading Examples -----------");
        // ----------- Method Overloading Examples -----------
        Calculator calcObj = new Calculator();  //Object creation,
        // will be used in all the calling

        // Overloading: method with 2 int param
        System.out.println("Overloading: method with 2 int param");
        calcObj.add(8, 3);                      // Output: Sum: 11

        // Overloading: method with 3 int param
        System.out.println("Overloading: method with 3 int param");
        calcObj.add(4, 3, 2);                   // Output: Sum: 9

        // Overloading: method with 1 int and 1 double param
        System.out.println(" Overloading: method with 1 int and 1 double param");
        calcObj.add(2, 2.5);                  // Output: Sum: 4.5

        // Overloading: method with String and int (different sequence)
        System.out.println("Overloading: method with String and int (different sequence)");
        calcObj.add("Total", 99);              // Output: Total: 99


        System.out.println("\n\n\n\n----------- Method Overriding Examples -----------");

        //ParentClass referenceName = new ChildClass();

        User u1 = new Admin();              // u1 is a reference pointing to Admin object
        User u2 = new Guest();              // u2 is a reference pointing to Guest object

        u1.login();                         // Calls overridden method in Admin
        u2.login();                         // Calls overridden method in Guest
    }
}
