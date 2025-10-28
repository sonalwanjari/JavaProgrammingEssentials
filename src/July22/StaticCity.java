package July22;
class State {
    static String city;
    static int population = 100000;
    //Static block run before anything else
    static {
        city = "Indore";
        System.out.println("Static block executed \n\"City set to = \" + city");
        System.out.println("Population of " + city + " is " + population);

        char C = 'A';  // Local variable inside static block
        System.out.println("Static block local variable = " + C);
    }
    // Constructor runs every time an object is created
    State() {
        population++;  // Increase population count
        System.out.println("\nConstructor called after static block or static methods");
        System.out.println("Updated Population of " + city + " is " + population);
    }
    // Static method – can be called without an object
    static void display() {
        System.out.println("\nStatic method display() called");
    }
}

// Main class
public class StaticCity {
    public static void main(String[] args) {
        System.out.println("Program Start: What runs first?\n");

        // Call static method  triggers class loading if not already done
        State.display();

        // Now create an object  constructor runs
        State obj = new State();
    }
}
