package July21;

class Animal { //Constructor
    String name; // Instance variable for the animal's name
    int age;     // Instance variable for the animal's age

    // 1. Constructor: Using 'this' to differentiate between instance variable and parameter
    Animal(String name, int age) {
        this.name = name; // 'this.name' refers to the instance variable
        this.age = age;   // 'this.age' refers to the instance variable
        System.out.println("Animal constructor called for: " + this.name);
    }

    // Method: Superclass method
    void makeSound() {
        System.out.println(this.name + " makes a general animal sound."); // Using 'this' for clarity
    }

    // Method that takes another Animal object (demonstrates 'this' passing itself)
    void greet(Animal anotherAnimal) {
        System.out.println(this.name + " greets " + anotherAnimal.name);
    }
}