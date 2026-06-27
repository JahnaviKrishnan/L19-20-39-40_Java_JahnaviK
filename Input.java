import java.util.Scanner;

 class Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking different types of input
        System.out.print("Enter an integer: ");
        int intVal = sc.nextInt();

        System.out.print("Enter a float: ");
        float floatVal = sc.nextFloat();

        System.out.print("Enter a double: ");
        double doubleVal = sc.nextDouble();

        System.out.print("Enter a character: ");
        char charVal = sc.next().charAt(0);         

        System.out.print("Enter a boolean (true/false): ");
        boolean boolVal = sc.nextBoolean();

        sc.nextLine();
        System.out.print("Enter a string: ");
        String strVal = sc.nextLine();

        
        System.out.println("\n--- Entered Values ---");
        System.out.println("Integer: " + intVal);
        System.out.println("Float: " + floatVal);
        System.out.println("Double: " + doubleVal);
        System.out.println("Character: " + charVal);
        System.out.println("Boolean: " + boolVal);
        System.out.println("String: " + strVal);

        sc.close();
    }
}