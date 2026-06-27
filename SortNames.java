import java.util.ArrayList;
import java.util.Collections;

public class SortNames {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Rahul");
        names.add("Aman");
        names.add("Zoya");
        names.add("Kiran");

        Collections.sort(names);

        System.out.println("Sorted Names:");

        for (String name : names) {
            System.out.println(name);
        }
    }
}