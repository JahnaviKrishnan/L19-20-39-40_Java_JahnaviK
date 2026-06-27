public class Lab9Q2 {
    void display(String msg) {
        System.out.println("String display: " + msg);
    }

    void display(int num) {
        System.out.println("Integer display: " + num);
    }

    public static void main(String[] args) {
        Lab9Q2 obj = new Lab9Q2();
        obj.display("Hello Java");
        obj.display(100);
    }
}