package collections;

import java.util.ArrayList;
import java.util.List;

// ArrayList: resizable, ordered list; allows duplicates.
public class ArrayListDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();

        names.add("Kioko");
        names.add("Amina");
        names.add("Wanjiru");
        names.add("Amina"); // duplicates allowed

        System.out.println("List        : " + names);
        System.out.println("Size        : " + names.size());
        System.out.println("get(1)      : " + names.get(1));
        System.out.println("contains()  : " + names.contains("Wanjiru"));
        System.out.println("indexOf()   : " + names.indexOf("Amina"));

        names.set(0, "Kioko Jr.");
        System.out.println("After set() : " + names);

        names.remove("Amina"); // removes first occurrence
        System.out.println("After remove(\"Amina\"): " + names);

        names.remove(0); // remove by index
        System.out.println("After remove(0)       : " + names);

        for (String name : names) {
            System.out.println("  -> " + name);
        }
    }
}
