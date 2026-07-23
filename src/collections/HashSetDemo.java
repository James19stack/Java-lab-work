package collections;

import java.util.HashSet;
import java.util.Set;

// HashSet: unordered collection of UNIQUE elements - duplicates are
// silently ignored.
public class HashSetDemo {
    public static void main(String[] args) {
        Set<String> cities = new HashSet<>();

        cities.add("Nairobi");
        cities.add("Mombasa");
        cities.add("Kisumu");
        cities.add("Nairobi"); // duplicate - ignored

        System.out.println("Set          : " + cities);
        System.out.println("Size         : " + cities.size()); // 3, not 4
        System.out.println("contains()   : " + cities.contains("Mombasa"));

        cities.remove("Kisumu");
        System.out.println("After remove : " + cities);

        for (String city : cities) {
            System.out.println("  -> " + city);
        }
    }
}
