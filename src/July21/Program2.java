package July21;

interface TV {
    //Interface : Defines a set of rules/behaviors for any type of TV.
    void powerOn();
    /* Abstract method: Turns the TV power ON/OFF.
     * Any class implementing this interface must provide its own way to power off */
    void powerOff();
}

/* SmartTV Abstract Class:
 * This is an abstract class that partially implements the TV interface */

abstract class SmartTV implements TV {

    /* This method is not abstract and has a body */
    void openApps() {
        System.out.println("Opening Smart TV Apps...");
    }

    /* Implementation of the powerOn() method from the TV interface */
    @Override // Indicates this method overrides a method from a parent or implements an interface method
    public void powerOn() {
        System.out.println("Smart TV is now ON");
    }

    // powerOff() is an abstract method from the TV interface.
    // It is NOT implemented here in SmartTV, which is allowed because SmartTV itself is abstract.
    // This means any concrete (non-abstract) class that extends SmartTV MUST implement powerOff().
}

/**
 * SamsungTV Concrete Class:
 * This is a concrete class that extends the abstract SmartTV class.
 * As a concrete class, it must provide implementations for all abstract methods
 * inherited from its parent abstract class (SmartTV) and any interfaces it implements (TV),
 * if those methods were not already implemented by its abstract parent.
 * This class can be instantiated (you can create `new SamsungTV()`).
 */
class SamsungTV extends SmartTV {

    /**
     * Implementation of the powerOff() method.
     * This method was declared in the TV interface and left unimplemented in the
     * abstract SmartTV class. Therefore, SamsungTV (being a concrete class)
     * must provide its specific way to power off.
     */
    @Override // Indicates this method implements an interface method
    public void powerOff() {
        System.out.println("Samsung TV is now OFF");
    }

    // SamsungTV also inherits the powerOn() method (implemented in SmartTV)
    // and the openApps() method (also implemented in SmartTV).
    // It doesn't need to re-implement them unless it wants to change their behavior.
}
