package July15;

//All 3 method types:
//Parameterized / Non-Parameterized
//Static / Non-Static
//Return type / Non-return type

public class OopsMethodType {

    //int sID; String name; char grade;

    // 1 - Static, Non-parameterized, no return type
    static void nonParam()
    {
        String name = "Chandler";
        int age = 30;
        char grade = 'A';
        System.out.println("\n== Static, Non-Parameterized== ");
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
        System.out.println("Student Grade: " + grade);
    }

    // 2 - Static, Parameterized, no return type
    static void Param(String name, int age, char grade)
    {
        System.out.println("\n==Static, Parameterized==");
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
        System.out.println("Student Grade: " + grade);
    }

    // 3 - Non-static, Non-parameterized, no return type
    void nonStatNP()
    {
        int a = 4,b = 8; int c = a+b;
        System.out.println("\n==Non-static, Non-parameterized==");
        System.out.println("Add a+b = " +c);

    }

    //4 - Non-static, Parameterized, no return type
    void nonStatP(int x, int y)
    {
        int z = x*y;
        System.out.println("\n==Non-static, Parameterized== \n x*y = " +z);
    }

    //5 - Parameterized with Return type
    String ReturnParam (String name)
    {
        return ("\n==Parameterized with Return type=="+"\nStudent Name : "+name);
    }

    //6 - Non-Parameterized with Return Type
    String ReturnNonParam()
    {
        return "\n==Non-Parameterized with Return Type==";
    }
//    float ReturnNonParam()
//    {
//        return 56.78%;
//    }

    //7 - Parameterized with no return type
    void ParamNoReturn (double p)
    {
        System.out.println("\n==Parameterized with no return type=="+"\nPercentage of Student : " + p);
    }

    //8 - Non-Parameterized with Return Type
    char NonParamReturn()
    {
        return 'A';
    }

}