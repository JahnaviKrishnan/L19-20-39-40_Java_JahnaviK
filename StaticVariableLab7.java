public class StaticVariableLab7 {
    static int count = 0;

    public static int incrementAndGetCount() {
        count++;
        return count;
    }

    public static void main(String[] args) {
        int currentCount = StaticVariableLab7.incrementAndGetCount();
        System.out.println("Current count: " + currentCount);

        int nextCount = StaticVariableLab7.incrementAndGetCount();
        System.out.println("Next count: " + nextCount);
    }
}