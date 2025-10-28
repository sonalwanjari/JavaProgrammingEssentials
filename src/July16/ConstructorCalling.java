package July16;

class Parent {
    Parent() { // ye hai constructor bcz class name = parent
        System.out.println("Parent constructor called");
    }

    void parentMethod() {
        System.out.println("Parent method");
    }
}

class Child extends Parent {
    Child() {
        System.out.println("Child constructor called");
    }

    void childMethod() {
        System.out.println("Child method");
    }
}

public class ConstructorCalling {
    public static void main(String[] args) {
        Child obj = new Child();
        Parent test = new Child();
        test.parentMethod();

        obj.childMethod();  // Accessible //#1
        obj.parentMethod(); // Accessible  //#2
        System.out.println("\n# So when you create a > Child object < ,\n" +
                "it calls the \"Parent constructor\" first then the Child’s. \n" +
                "and, it calls \"Child's method\" first and then Parent's");
        System.out.println();


        /// Testing
        System.out.println("Calling Inheritance P2 below ");
        Subject obj2 = new Subject();  // Child object creation
        obj2.teach();
        obj2.solveMath();
        System.out.println();
        System.out.println("Calling Inheritance P1 below ");
        Car obj3 = new Car();
        obj3.startEngine();
        obj3.drive();




    }
}
