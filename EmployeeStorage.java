class Employee {
    int id;
    String name;
    double salary;

    // Default constructor
    Employee() {
        this(0, "Unknown", 0.0);  // calls the 3-arg constructor
    }

    // Constructor with only id
    Employee(int id) {
        this(id, "Unknown", 0.0);  // calls the 3-arg constructor
    }

    // Constructor with id and name
    Employee(int id, String name) {
        this(id, name, 0.0);  // calls the 3-arg constructor
    }

    // Full constructor
    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
    }
}

public class EmployeeStorage {
    public static void main(String[] args) {
        // Different ways of creating employees using constructor chaining
        Employee e1 = new Employee();
        Employee e2 = new Employee(101);
        Employee e3 = new Employee(102, "Alice");
        Employee e4 = new Employee(103, "Bob", 50000);

        // Display all employees
        e1.display();
        e2.display();
        e3.display();
        e4.display();
    }
}
