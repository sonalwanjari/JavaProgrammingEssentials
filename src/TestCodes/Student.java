package TestCodes;

public class Student {

    int sID; String name; char grade; //Global Variable

//    void printStudentData()
//    {
//        System.out.println(sID + "  " +name + "  " +grade + " ");
//    }

    Student(int i, String n, char g)// Parameterized constructor
    {
        sID = i; name = n; grade = g; // assigning global variable as local variables
        System.out.println(sID + "  " +name + "  " +grade + " ");

    }

    void genPrint()
    {
        System.out.println(" Printing void genPrint");
    }

    public static void main(String[] args) {

        Student sObj = new Student(003,"Harry",'A');//Using constructor i'm creating an object also using this to call other methods of void
       // sObj.printStudentData();

        Student sObj2 = new Student(004,"Ron",'B');
       // sObj2.printStudentData();

    }
}
