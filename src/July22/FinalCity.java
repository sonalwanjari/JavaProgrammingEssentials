package July22;
// Parent Class: Place
class Place {
    final String city = "Indore"; // Final variable – can't be changed once assigned
    // Constructor
    Place() {
        // This creates a NEW local variable, not changing the final field
        String city = "Bhopal"; // This shadows the final variable, valid but confusing

        System.out.println("\nConstructor Local city = " + city);//Bhopal
        System.out.println("\nFinal Parent class variable city = " + this.city);
        // Indore
    }
    // Static Method: can run without object
    static void Update() {
        String city = "Mumbai"; // Again, local variable — NOT modifying class-level final one
        System.out.println("\nStatic Method city = " + city);
        // Cannot use 'this' in static context, System.out.println(this.city); // causes error
    }
    // Final OUTPUT method – can be called, but not overridden in subclass
    final void outputP() {
        System.out.println("\nValue of \"Place\" method with final String = " + city); // Prints: Indore
        System.out.println("\nAgain, using class variable city = " + this.city); // Prints: Indore
    }
}
// Child Class: Food
class Food extends Place {
    final String dish = "Poha"; // Final variable

    // Cannot override outputP() because it's final in parent

    void outputC() {
        System.out.println("Eating: " + dish);
    }
}
// Main Class: FinalCity
public class FinalCity {
    public static void main(String[] args) {
        // Create object of child class — runs "Place" constructor first
        Food childObj = new Food();
        // Call inherited final method from parent
        childObj.outputP();  // Can be called, not overridden
        //Call method of child class
        childObj.outputC();
        // Call Place constructor
        Place objC = new Place();
        // Call static method from Place class
        Place.Update();
    }
}
