package July21;
/*
this keyword usage:
1) To refer to current class instance variable
2) To invoke current class method
3) To call constructor in constructor chaining
*/
public class Parent {
    String name;
    int age;
    String office;
    // Constructor: Initializes instance variables using 'this'
    Parent(String name, int age, String office) { // Parameterized Constructor
        this.name = name; // 'this.name' refers to the instance variable
        this.age = age;   // 'this.age' refers to the instance variable
        this.office = office;
        System.out.println("Parent constructor : \nDisplaying " +
                "Name & Age using (this) ==>" + this.name + ", " + this.age);
    }

    // Method to display information
    void output() {
        System.out.println("Hello my name is " + this.name);
        System.out.println("I am of age " + this.age);
    }
}

class Student {
    // Instance variables to store student's name and age
    String name;
    int age;
    /* Default Constructor:
     * This constructor is called when a Student object is created without any arguments (Student()).
     * Eg. of constructor chaining using 'this()'.
     * It calls the parameterized constructor (Student(String name, int age)) with default values ("Max", 56).
     */
    Student() { //Default Constructor
        this("Max", 56); // Calls the parameterized constructor of the current class
        System.out.println("Default constructor called");
    }

    /* Parameterized Constructor:
     * This constructor is called when a Student object is created with a name and age (e.g. Student("Alice", 20)).
     * It uses 'this.name' and 'this.age' to differentiate between the instance variables
     * of the object and the method parameters with the same names.
     */
    Student(String name, int age) {
        this.name = name; // 'this.name' refers to the instance variable 'name'
        this.age = age;   // 'this.age' refers to the instance variable 'age'
        System.out.println("Parameterized constructor called");
    }

    /* print() method:
     * This method is used to print the name and age of the Student object.
     * It accesses the instance variables 'name' and 'age' directly.
     */
    void print() {
        System.out.println("Name: " + name + ", Age: " + age);
       // System.out.println("USING THIS \nName: " + this.name + ", Age: " + this.age);
    }
}