package July21;

public class Rectangle {
    int length;
    int width;
    String color;

    // Constructor 1: Takes length and width, sets default color
     Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
        this.color = "Red"; // Default color
    }

    // Constructor 2: Takes length, width, and color
     Rectangle(int length, int width, String color) {
        // Calls the first constructor to initialize length and width
        this(length, width);
        this.color = color; // Then sets the specific color
    }

    public void display() {
        System.out.println("Length: " + length + ", Width: " + width + ", ChildColor: " + color);
    }
}

// Usage:
// Rectangle rect1 = new Rectangle(10, 5); // Uses Constructor 1
// rect1.display(); // Output: Length: 10, Width: 5, ChildColor: Red

// Rectangle rect2 = new Rectangle(7, 3, "Blue"); // Uses Constructor 2
// rect2.display(); // Output: Length: 7, Width: 3, ChildColor: Blue