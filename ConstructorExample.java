class Demo {
    int x;

    // Default constructor (no arguments)
    Demo() {
        x = 0;
        System.out.println("Default constructor called, x = " + x);
    }

    // Parameterized constructor
    Demo(int val) {
        x = val;
        System.out.println("Parameterized constructor called, x = " + x);
    }

    // No-argument constructor with a simple print
    Demo(String msg) {
        System.out.println("No-argument style constructor with message: " + msg);
    }
}

public class ConstructorExample {
    public static void main(String[] args) {
        Demo d1 = new Demo();          // calls default constructor
        Demo d2 = new Demo(10);        // calls parameterized constructor
        Demo d3 = new Demo("Hello!");  // calls no-argument style constructor with message
    }
}