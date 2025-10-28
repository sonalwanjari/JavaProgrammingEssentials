package July18;
//Example
public class Calculator {

    // Overloading by number of arguments (2 integers)
    void add(int a, int b) { //Same method name: add | Different number of arguments
        System.out.println("Sum (2 ints): " + (a + b));
        System.out.println("Sum (2 ints): " + (a+b));
    }

    // Overloading by number of arguments (3 integers)
    void add(int a, int b, int c) {
        System.out.println("Sum (3 ints): " + (a + b + c));
    }

    // Overloading by data type (1 int, 1 double)
    void add(int a, double b) { //Same number of arguments, but data types differ: int ,double
        System.out.println("Sum (int & double): " + (a + b));
    }

    // Overloading by sequence and type (String followed by int)
    void add(String total, int value) {
        System.out.println(total + " (String) : (int) " + value);
    }
}
