package July16;

//Parent class
class Vehicle {

    void startEngine() {
        System.out.println("Engine started");
    }
}

//Child class
class Car extends Vehicle {

    void drive() {
        System.out.println("Car is driving |>>>");
    }
}

class Signal extends Car {

    void stops() {
        System.out.println("Car has stopped!!!");
    }
}

// Main class
public class InheritanceP1 {
    public static void main(String[] args) {
        Car carObj = new Car();          // Child class object
        carObj.startEngine();           // Inherited from Parent
        carObj.drive();                 // Own method

//        Signal dObj = new Signal();
//        dObj.stops();
//        dObj.startEngine();
//        dObj.drive();
    }
}
