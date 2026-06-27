// Returning Object from Method
// LAB 11 : 3. Write a Java program to create a Car class with model and price. Write a method that creates and returns a Car object.

class CarLab11 {
    String model;
    int price;

    CarLab11(String model, int price) {
        this.model = model;
        this.price = price;
    }

    static CarLab11 createCar() {
        return new CarLab11("Tesla Model 3", 40000);
    }

    public static void main(String[] args) {
        CarLab11 myCar = createCar();
        System.out.println("Car Model: " + myCar.model);
        System.out.println("Price    : $" + myCar.price);
    }
}