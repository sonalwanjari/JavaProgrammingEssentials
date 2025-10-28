package July21;

// Main class is now a top-level class and contains the main method
public class MainClass {

    static class Main {
        public static void main(String[] args) {
            System.out.println("--- Demonstrating Parent Class ---");
            Parent parentObj = new Parent("Kelly", 78, "\"Dundder Mifflin\"");
            parentObj.output();

            System.out.println("\n--- Demonstrating Child Class ---");
            // No need for prefix if Main is in the same package
            Child childObj = new Child(56, 45);
            childObj.output(); // This will call the overridden output method in Child i.e with Super keywords
        }
    }










    static class MainStudent {
        public static void main(String[] args) {
            Student nonParamObj = new Student(); //calls default -> which calls parameterized
            nonParamObj.print();
           Student paramObj = new Student("Jim",34); // directly calls parameterized
           nonParamObj.print(); paramObj.print();
        }
    }















    static class Abstract {
        public static void main(String[] args) {
            ParentShape s1 = new ChildCircle();
            ParentShape s2 = new ChildSquare();

            s1.display();
            s1.areaOfShape();

            s2.display();
            s2.areaOfShape();
        }
    }

    static class Interface {
        public static void main(String[] args) {
            ParentPaper doc1 = new ChildColor();
            ParentPaper doc2 = new ChildReport();

            doc1.display();
            doc2.display();
        }
    }

    static class SmartMain {
        public static void main(String[] args) {
            SamsungTV tv = new SamsungTV();
            tv.powerOn();     // From abstract class
            tv.openApps();    // From abstract class
            tv.powerOff();    // From SamsungTV
        }
    }

}

