package July21;

abstract class ParentShape {
    abstract void areaOfShape(); // abstract method

    void display() {      // concrete method
        System.out.println("Calculating area of Shapes");
    }
}

class ChildCircle extends ParentShape {
    double r = 5;
    void areaOfShape() { // Abstract void
        double area = 3.14 * r * r;
        System.out.println("Area of ChildCircle: " + area);
    }
}

class ChildSquare extends ParentShape {
    int s = 4;
    void areaOfShape() {
        int side = s * s;
        System.out.println("Area of ChildSquare: " + side);
    }
}

