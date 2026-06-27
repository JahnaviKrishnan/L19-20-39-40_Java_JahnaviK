public class CopyConstructorLab5 {
    int x;

    public CopyConstructorLab5() {
        x = 10;
        System.out.println("Public constructor called. x = " + x);
    }

    private CopyConstructorLab5(int a) {
        x = a;
        System.out.println("Private constructor called. x = " + x);
    }

    protected CopyConstructorLab5(String s) {
        x = 20;
        System.out.println("Protected constructor called. Message: " + s);
    }

    public static void main(String[] args) {
        CopyConstructorLab5 c1 = new CopyConstructorLab5();
        System.out.println("c1.x = " + c1.x);
        CopyConstructorLab5 c2 = new CopyConstructorLab5(50);
        System.out.println("c2.x = " + c2.x);
        CopyConstructorLab5 c3 = new CopyConstructorLab5("Hello");
        System.out.println("c3.x = " + c3.x);
    }
}