class Vehicle {
    private String brand;
    protected int speed;
    String fuelType;

    Vehicle() {
        brand = "Unknown";
        speed = 0;
        fuelType = "Not Set";
    }

    Vehicle(String b, int s, String f) {
        brand = b;
        speed = s;
        fuelType = f;
    }

    public void setDetails(String b, int s, String f) {
        brand = b;
        speed = s;
        fuelType = f;
    }

    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("--------------------");
    }
}

public class Lab9Q3 {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle();
        v1.displayDetails();

        Vehicle v2 = new Vehicle("Toyota", 120, "Petrol");
        v2.displayDetails();

        Vehicle v3 = new Vehicle();
        v3.setDetails("Tesla", 150, "Electric");
        v3.displayDetails();
    }
}class Vehicle {
    private String brand;
    protected int speed;
    String fuelType;

    Vehicle() {
        brand = "Unknown";
        speed = 0;
        fuelType = "Not Set";
    }

    Vehicle(String b, int s, String f) {
        brand = b;
        speed = s;
        fuelType = f;
    }

    public void setDetails(String b, int s, String f) {
        brand = b;
        speed = s;
        fuelType = f;
    }

    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("--------------------");
    }
}

public class Lab9Q3 {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle();
        v1.displayDetails();

        Vehicle v2 = new Vehicle("Toyota", 120, "Petrol");
        v2.displayDetails();

        Vehicle v3 = new Vehicle();
        v3.setDetails("Tesla", 150, "Electric");
        v3.displayDetails();
    }
}