//Write a Java program to create an Employee class and use constructor chaining with this() to initialize employee ID, name, and salary.S
class Employeelab14 {
    int empId;
    String name;
    double salary;

    Employeelab14() {
        this(101);
        System.out.println("Default Constructor");
    }

    Employeelab14(int empId) {
        this(empId, "Anikha");
    }

    Employeelab14(int empId, String name) {
        this(empId, name, 50000);
    }

    Employeelab14(int empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        Employeelab14 e = new Employeelab14();
        e.display();
    }
}