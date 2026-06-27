//Write a Java program to create a *University* class with a static nested class *Department* that stores department details and displays them.
class University {

    static class Department {
        String deptName;
        int students;

        Department(String deptName, int students) {
            this.deptName = deptName;
            this.students = students;
        }

        void display() {
            System.out.println("Department: " + deptName);
            System.out.println("Students: " + students);
        }
    }
}

public class UniversityDepartmentDemo {
    public static void main(String[] args) {

        University.Department d =
                new University.Department("CSE", 120);

        d.display();
    }
}