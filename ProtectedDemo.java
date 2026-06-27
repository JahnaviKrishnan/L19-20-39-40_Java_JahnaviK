class Parent {
    protected int number = 42;  
}

class Child extends Parent {
    void showNumber() {
        
        System.out.println("Accessing protected variable from child: " + number);
    }
}

public class ProtectedDemo {
    public static void main(String[] args) {
        Child c = new Child();
        c.showNumber();
    }
}