//Write a Java program to create an Employee class with salary. Pass the object to a method and increase the salary by 10%.
class Employee2Lab11 {
    double salary;

    Employee2Lab11(double salary) {
        this.salary = salary;
    }
}

public class Main {

    static void increaseSalary(Employee2Lab11 e) {
        e.salary = e.salary + (e.salary * 0.10);
    }

    public static void main(String[] args) {
        Employee2Lab11 e1 = new Employee2Lab11(50000);

        increaseSalary(e1);

        System.out.println("Updated Salary: " + e1.salary);
    }
}