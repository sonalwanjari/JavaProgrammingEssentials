package July15;
//Constructor doesnt return any value
public class Constructors {

     /* 1. Non-Parameterized Constructor
     * This constructor is called when you create an object without passing any params */
    Constructors() {
        System.out.println("==This is the Non-Parameterized Constructor==");
    }

     /* 2. Parameterized Constructor
     * This constructor is called when you pass params (like name, age) while creating an object  */
    Constructors(String name, int age) {
        System.out.println("==This is the Parameterized Constructor==");
        System.out.println("Student Name: " + name + ", Age: " + age);
    }

     /* 3. Non-static, void, non-parameterized
     * Can be used to display messages or perform actions ,needs an object to call as it's not static*/
    void print() {
        System.out.println("void display() method is called");
    }

     /* 4. Method with Return Type (String)*/
    String studName(String sname) {
        return "Student Name: " + sname;
    }

    /* 5. Method with Return Type (float)*/
    float perct(int a, int b) {
        return (float) (a * b) / 100;
    }

    public static void main(String[] args) {

        /* Using Non-Parameterized Constructor
         No params are passed, create an Object 'objNP' & call other non-static methods */
        System.out.println("\n~~~PSVM Non-Parameterized Constructor~~~");

        Constructors objNP = new Constructors(); // At the time object creation constructor is automatically invoked here

        System.out.println(objNP.studName("Riya")); // calling method with return value to display student name
        objNP.print(); // normal regular method
        System.out.println("Percentage of Student: " + objNP.perct(2, 3) + "%"); // calling method with return

        /* Using Parameterized Constructor
         params ("Andy", 56) are passed.
         new object 'objPm' is used here */
        System.out.println("\n~~~PSVM Parameterized Constructor~~~");

        Constructors objPm = new Constructors("Andy", 56); // constructor with parameters

        System.out.println(objPm.studName("Kelly")); // calling method with return value to display student name

        objPm.print(); // normal method call again
        System.out.println("Percentage of Student: " + objPm.perct(64, 78) + "%");
    }
}
