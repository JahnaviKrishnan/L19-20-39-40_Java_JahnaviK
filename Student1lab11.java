//Write a Java program to create a Student class and return a Student object from a method with initialized values.
class Student1lab11 {
    int id;
    String name;

    Student1lab11(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class Main {

    static Student1lab11 createStudent() {
        Student1lab11 s = new Student1lab11(1, "Ahmed");
        return s;
    }

    public static void main(String[] args) {
        Student1lab11 s1 = createStudent();

        System.out.println(s1.id);
        System.out.println(s1.name);
    }
}