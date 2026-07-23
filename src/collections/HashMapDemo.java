package collections;

import java.util.HashMap;
import java.util.Map;

// HashMap: key-value pairs, keys are unique, unordered.
public class HashMapDemo {
    public static void main(String[] args) {
        Map<String, Double> prices = new HashMap<>();

        prices.put("Bread", 60.0);
        prices.put("Milk", 55.0);
        prices.put("Eggs", 350.0);
        prices.put("Bread", 65.0); // overwrites previous value for "Bread"

        System.out.println("Map          : " + prices);
        System.out.println("get(\"Milk\")  : " + prices.get("Milk"));
        System.out.println("containsKey(): " + prices.containsKey("Eggs"));
        System.out.println("size()       : " + prices.size());

        prices.remove("Eggs");
        System.out.println("After remove : " + prices);

        for (Map.Entry<String, Double> entry : prices.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        // getOrDefault avoids null checks
        double flourPrice = prices.getOrDefault("Flour", 0.0);
        System.out.println("Flour price (default): " + flourPrice);
    }
}
