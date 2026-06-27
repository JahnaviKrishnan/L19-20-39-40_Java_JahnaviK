// LAB 11 - 1. Write a Java program to demonstrate method overriding using a class Vehicle with a method start(), and subclasses Car and Bike overriding the start() method.
class Vehicle {
    void start() {
        System.out.println("Vehicle is starting...");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car starts with a key ignition.");
    }
}

class Bike extends Vehicle {
    @Override
    void start() {
        System.out.println("Bike starts with a self-start button or kick.");
    }
}

public class TestVehicle {
    public static void main(String[] args) {
        Vehicle myVehicle = new Vehicle();
        Vehicle myCar = new Car();   // Upcasting
        Vehicle myBike = new Bike(); // Upcasting

        myVehicle.start();
        myCar.start();   // Calls the overridden method in Car
        myBike.start();  // Calls the overridden method in Bike
    }
}