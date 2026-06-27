class Demo {
    int x;
    String msg;

    // Default constructor
    Demo() {
        x = 0;
        msg = "Default";
        System.out.println("Default constructor called, x = " + x + ", msg = " + msg);
    }

    // Parameterized constructor
    Demo(int val, String text) {
        x = val;
        msg = text;
        System.out.println("Parameterized constructor called, x = " + x + ", msg = " + msg);
    }

    // Copy constructor
    Demo(Demo other) {
        this.x = other.x;
        this.msg = other.msg;
        System.out.println("Copy constructor called, copied values: x = " + x + ", msg = " + msg);
    }
}

public class Demo1 {
    public static void main(String[] args) {
        Demo d1 = new Demo();                  // default
        Demo d2 = new Demo(10, "Hello");       // parameterized
        Demo d3 = new Demo(d2);                // copy constructor
    }
}