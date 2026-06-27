public class EvenNumbers {
    public static void main(String[] args) {
        int i = 2; // start from the first even number

        while (i <= 100) {
            System.out.println(i);
            i += 2; // move to the next even number
        }
         // Start from 1 (first odd number), go up to 100
        for (int j = 1; j <= 100; j += 2) {
            System.out.println(j);
        }
    }
}