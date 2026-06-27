class Lab9Q4 {
    String name;
    double salary;
    static int totalEmployees = 0;

    Lab9Q4(String n, double s) {
        name = n;
        salary = s;
        totalEmployees++;
    }

    void display() {
        System.out.println("Name: " + name + ", Salary: " + salary);
    }

    static void displayTotalEmployees() {
        System.out.println("Total Employees: " + totalEmployees);
    }
}

public class Lab10Q4 {
    public static void main(String[] args) {
        Lab9Q4 e1 = new Lab9Q4("Alice", 50000);
        Lab9Q4 e2 = new Lab9Q4("Bob", 60000);
        Lab9Q4 e3 = new Lab9Q4("Charlie", 55000);

        e1.display();
        e2.display();
        e3.display();

        Lab9Q4.displayTotalEmployees();
    }
}