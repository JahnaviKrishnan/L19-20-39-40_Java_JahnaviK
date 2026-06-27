public class OverloadExample {


    public void display(String str) {
        System.out.println("String: " + str);
    }

    public void display(int num) {
        System.out.println("Integer: " + num);
    }

    public static void main(String[] args) {
        OverloadExample obj = new OverloadExample();

        obj.display("asdfghjkl");
        obj.display(123);
    }
}