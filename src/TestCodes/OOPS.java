package TestCodes;

public class OOPS {

    // 1) No params and No return value

    void m1()
    {
        System.out.println("Hello from method void m1");
    }

    // 2) No params but Return Value

    String m2() //instead of void we chose String because that's what we are returning below
    {
        return "Hi from method String m2";
    }

    // 3) Takes params but No return value

    void m3(String name)
    {
        System.out.println("My name is " +name);
    }

    // 4) Takes params & Returns value

    String m4(String color)
    {
        System.out.println("Fav color " +color);
        return " ";
    }

    public static void main(String[] args) {

        // this is called Object creation for calling a non-static method.
        // As object has been created use it for calling other methods

        OOPS callm1 = new OOPS();

        //for calling a return type we have to store it in some variable of the same data type, here String
        String s2 = callm1.m2();
        System.out.println("Calling method in the sout itself "+callm1.m2()); //<=== Can also we written as this
        System.out.println(s2); // writing Sout bcs we need to display that string

       //the String type "name" is being passed here
        callm1.m3("Anthony Gonsalvis");
        callm1.m3("Only passing names here");
        callm1.m3(" <-- is constant, & only thing we change is Names ");

        String s4 = callm1.m4("Blue");
        String s4a = callm1.m4("Green");
        String s4b = callm1.m4("Black");
        String s4c = callm1.m4("Red");
        String s4d = callm1.m4("Green");

        System.out.println(s4); System.out.println(s4a); System.out.println(s4b);
        System.out.println(s4c); System.out.println(s4d);

    }

}
