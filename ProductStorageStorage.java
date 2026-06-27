class ProductStorage {
    int id;
    String name;
    double cost;

    // Default constructor
    ProductStorage() {
        this(0, "Unknown", 0.0);  // calls the 3-arg constructor
    }

    // Constructor with only id
    ProductStorage
    (int id) {
        this(id, "Unknown", 0.0);  // calls the 3-arg constructor
    }

    // Constructor with id and name
    ProductStorage(int id, String name) {
        this(id, name, 0.0);  // calls the 3-arg constructor
    }

    // Full constructor
    ProductStorage(int id, String name, double cost) {
        this.id = id;
        this.name = name;
        this.cost = cost;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", cost: " + cost);
    }
}

public class ProductStorageStorage {
    public static void main(String[] args) {
        // Different ways of creating ProductStorages using constructor chaining
        ProductStorage e1 = new ProductStorage();
        ProductStorage e2 = new ProductStorage(101);
        ProductStorage e3 = new ProductStorage(102, "Alice");
        ProductStorage e4 = new ProductStorage(103, "Bob", 50000);

        // Display all ProductStorages
        e1.display();
        e2.display();
        e3.display();
        e4.display();
    }
}
