package TestCodes;

public class TestPoly {
//    public static void main(String[] args) {
//
//        TestPoly objNew = new Statement();
//        Statement objNew2 = new TestPoly();
//
//
//        objNew.add(34, 89);
//        objNew.multy(67.9, 45);
//
//       //Since "objNew" is declared as TestPoly, it can only access methods available in TestPoly (i.e., add and multy).
//
//        objNew2.output("Hello1","Hello2",99.7);
//
//    }

    void add(int A, int B) {
        System.out.println("Add the numbers : " + A + B);
    }

    void multy(double C, int D) {
        System.out.println("Multi the numbers :" + C + D);
    }


    class Statement extends TestPoly {
        void output(String o1, String o2, double n3) {
            System.out.println(o1 + o2);
            System.out.println(o1 + n3);
        }
    }
}

