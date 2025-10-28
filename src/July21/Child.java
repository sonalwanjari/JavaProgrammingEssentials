package July21;

public class Child extends Parent { // Child class now extends Parent
    int x, y, z;

    // Child class constructor
    Child(int x, int y) {
        // Calls the constructor of the superclass (Parent) using 'super()'
        super("Phill", 45,"\"Dundder Mifflin\""); // Passing values to Parent's constructor
        System.out.println("Here we have used SUPER KEYWORD for PARENT Constructor");
        this.x = x; // 'this.x' refers to the instance variable of Child
        this.y = y; // 'this.y' refers to the instance variable of Child
        this.z = x * y;
        this.office = office; // Created in Parent
        System.out.println("Child constructor created with calculation X * Y : " + this.z);
    }

    // Overriding the output method from Parent
    @Override
    /*
    If you have a method in your Parent class - like output(), and you override that same
    method in your Child (subclass), then from inside the Child's overridden method,
    you can use super.methodName() to specifically call the version of that method from the Parent class.
    */
    void output() {
        // Accessing inherited 'name' and 'age' using super
        int age1 = super.age;
        String name2 = super.name;
        System.out.println("Using super.methodName()");
        System.out.println("I am " + name2 + " & my age is " + age1);

        // we can also call it as --> using super directly with var "super.variableName"
        System.out.println("Using Super. method directly with super.variableName");
        System.out.println("I am " + super.name + " & my age is " + super.age);
        System.out.println("My calculation is " + z);
        System.out.println("My Office is " +office);

    }
}