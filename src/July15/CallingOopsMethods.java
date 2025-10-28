package July15;

public class CallingOopsMethods {

    public static void main(String[] args)
    {
        // 1 - Static, Non-parameterized, no return type
        OopsMethodType.nonParam();

        // 2 - Static, Parameterized, no return type
        OopsMethodType.Param("Mike",10,'B');

        // 3 - Non-static, Non-parameterized, no return type
        OopsMethodType studObj = new OopsMethodType(); // Object created here, can use it for all non-static methods
        studObj.nonStatNP();

        //4 - Non-static, Parameterized, no return type
        studObj.nonStatP(2,3);

        //5 - Parameterized with Return type
        String return1 = studObj.ReturnParam("Pam");
        System.out.println(return1);

        //6 - Non-Parameterized with Return Type
        String return2 = studObj.ReturnNonParam();
        System.out.println(return2);

        //7 - Parameterized with no return type
        studObj.ParamNoReturn(66.7);

        //8 - Non-Parameterized with Return Type
        studObj.NonParamReturn();
        char return3 = studObj.NonParamReturn();

        System.out.println("==Non-Parameterized with Return Type== \nGrade of Student is " +return3);

    }

}
