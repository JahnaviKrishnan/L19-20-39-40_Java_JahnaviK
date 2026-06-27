// Class 1
class Car {
    String brand;
    Car(String brand) {
        this.brand = brand;
    }
    void display() {
        System.out.println("Car brand: " + brand);
    }
}

// Class 2
class Dog {
    String name;
    Dog(String name) {
        this.name = name;
    }
    void bark() {
        System.out.println(name + " says Woof!");
    }
}

// Class 3
class Book {
    String title;
    Book(String title) {
        this.title = title;
    }
    void showTitle() {
        System.out.println("Book title: " + title);
    }
}

// Main class
public class Classes {
    public static void main(String[] args) {
        // Creating 3 objects from 3 classes
        Car car1 = new Car("Toyota");
        Dog dog1 = new Dog("Buddy");
        Book book1 = new Book("Java Basics");

        // Using the objects
        car1.display();
        dog1.bark();
        book1.showTitle();
    }
}