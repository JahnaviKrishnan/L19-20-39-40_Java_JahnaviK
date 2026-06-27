//Write a Java program to create a Hospital class with Patient details, pass the object to update diagnosis and display updated information.// Hospital.java
class Patient {
    private String name;
    private int age;
    private String diagnosis;

    // Constructor
    public Patient(String name, int age, String diagnosis) {
        this.name = name;
        this.age = age;
        this.diagnosis = diagnosis;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    // Method to update diagnosis
    public void updateDiagnosis(String newDiagnosis) {
        this.diagnosis = newDiagnosis;
    }

    // Display patient details
    public void displayInfo() {
        System.out.println("Patient Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Diagnosis: " + diagnosis);
    }
}

class Hospital {
    // Method to update patient diagnosis
    public void updatePatientDiagnosis(Patient patient, String newDiagnosis) {
        patient.updateDiagnosis(newDiagnosis);
        System.out.println("\nDiagnosis updated successfully!");
    }
}

public class HospitalDemo {
    public static void main(String[] args) {
        // Create a patient object
        Patient p1 = new Patient("Rahul Sharma", 35, "Flu");

        System.out.println("Before Update:");
        p1.displayInfo();

        // Create hospital object
        Hospital hospital = new Hospital();

        // Update diagnosis
        hospital.updatePatientDiagnosis(p1, "Pneumonia");

        System.out.println("\nAfter Update:");
        p1.displayInfo();
    }
}
