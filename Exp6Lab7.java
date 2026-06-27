class Shape {
    double areaCircle(double radius) {
        return 3.14 * radius * radius;
    }

    double areaRectangle(double length, double breadth) {
        return length * breadth;
    }

    double areaSquare(int side) {
        return side * side;
    }
}

public class Exp6Lab7 {
    public static void main(String[] args) {
        Shape s = new Shape();

        System.out.println("Area of Circle: " + s.areaCircle(5));
        System.out.println("Area of Rectangle: " + s.areaRectangle(4, 6));
        System.out.println("Area of Square: " + s.areaSquare(4));
    }
}