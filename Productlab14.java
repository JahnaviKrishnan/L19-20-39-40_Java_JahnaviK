//Write a Java program to create a Product class that uses constructor chaining to initialize product information and calculate the total cost of purchased items.
class Productlab14 {
    int productId;
    String productName;
    double price;
    int quantity;

    Productlab14() {
        this(1);
    }

    Productlab14(int productId) {
        this(productId, "Laptop");
    }

    Productlab14(int productId, String productName) {
        this(productId, productName, 50000);
    }

    Productlab14(int productId, String productName, double price) {
        this(productId, productName, price, 2);
    }

    Productlab14(int productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    void calculateTotalCost() {
        double total = price * quantity;
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Cost: " + total);
    }

    public static void main(String[] args) {
        Productlab14 p = new Productlab14();
        p.calculateTotalCost();
    }
}