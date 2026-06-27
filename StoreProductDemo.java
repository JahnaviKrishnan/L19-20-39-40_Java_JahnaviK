//Write a Java program to create a *Store* class with a static nested class *Product* that stores and displays product information.
class Store {

    static class Product {
        String name;
        double price;

        Product(String name, double price) {
            this.name = name;
            this.price = price;
        }

        void display() {
            System.out.println("Product Name: " + name);
            System.out.println("Price: " + price);
        }
    }
}

public class StoreProductDemo {
    public static void main(String[] args) {
        Store.Product p = new Store.Product("Laptop", 50000);

        p.display();
    }
}