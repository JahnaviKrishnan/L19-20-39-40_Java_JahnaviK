//Write a Java program where a Person object is passed to a method, updated inside the method, and then returned back.
// PersonDemo.java
class Person {
    private String name;
    private int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Display method
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class PersonDemo {

    // Method that takes a Person object, updates it, and returns it
    public static Person updatePerson(Person p) {
        p.setName("Updated " + p.getName());
        p.setAge(p.getAge() + 1); // increment age
        return p;
    }

    public static void main(String[] args) {
        // Create a Person object
        Person person1 = new Person("Jahnavi", 22);

        System.out.println("Before Update:");
        person1.displayInfo();

        // Pass object to method and get updated object
        Person updatedPerson = updatePerson(person1);

        System.out.println("\nAfter Update:");
        updatedPerson.displayInfo();
    }
}
