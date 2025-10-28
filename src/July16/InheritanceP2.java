package July16;

//Parent class
class Teacher {

    void teach() {
        System.out.println("Teaching students");
    }
}

// Child class
class Subject extends Teacher { // Teacher is Parent

    void solveMath() {
        System.out.println("Solving Mathematics problems *%-+");
    }
}

public class InheritanceP2 {
    public static void main(String[] args) {

        System.out.println("\n=== Using Child Object ===");
        Subject childObj = new Subject();  // Child class object
        childObj.teach();       // Inherited from parent
        childObj.solveMath();   // child's method

        System.out.println("\n=== Using Parent Object ===");
        Teacher parentObj = new Teacher();  // Parent class object
        parentObj.teach();      // Only parent method available

        ////parentObj.solveMath(); Not allowed – Compile-time error

        //System.out.println();
//        System.out.println("__Calling Child Constructor");
//        ///Test
//        Child nObj1 = new Child();
//        nObj1.parentMethod();
    }
}
