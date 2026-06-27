//Write a Java program to create a BankAccount class with balance. Update the balance after deposit using object passing.
public class BankAccount2 {
    double balance;

    BankAccount2(double balance) {
        this.balance = balance;
    }

    static void deposit(BankAccount2 b, double amount) {
        b.balance = b.balance + amount;
    }

    public static void main(String[] args) {
        BankAccount2 b1 = new BankAccount2(1000);

        deposit(b1, 500);

        System.out.println("Updated Balance: " + b1.balance);
    }
}