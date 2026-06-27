//Write a Java program to create a Student class with marks. Pass the object to a method and update the marks, then display updated values.
class Student2Lab11 {
    int marks;

    Student2Lab11(int marks) {
        this.marks = marks;
    }
}

public class Main {

    static void updateMarks(Student2Lab11 s) {
        s.marks = 90;
    }

    public static void main(String[] args) {
        Student2Lab11 s1 = new Student2Lab11(70);

        updateMarks(s1);

        System.out.println("Updated Marks: " + s1.marks);
    }
}