// Iteration on HashMap

import java.util.HashMap;
import java.util.Iterator;

public class IterationOnHashMaps {

    public static void main(String[] args) {

        // 1. Create HashMap
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Apple", 50);
        map.put("Banana", 30);
        map.put("Orange", 20);

        // 2. Iterate using keySet()
        System.out.println("Iterate using keySet():");
        for (String key : map.keySet()) {
            System.out.println(key + " -> " + map.get(key));
        }

        // 3. Iterate using entrySet()
        System.out.println("\nIterate using entrySet():");
        for (HashMap.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // 4. Iterate using forEach() and lambda
        System.out.println("\nIterate using forEach():");
        map.forEach((key, value) -> System.out.println(key + " -> " + value));

        // 5. Iterate using Iterator
        System.out.println("\nIterate using Iterator:");
        Iterator<HashMap.Entry<String, Integer>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            HashMap.Entry<String, Integer> entry = it.next();
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // 6. Safe removal while iterating
        System.out.println("\nRemoving entries with value < 40 while iterating:");
        Iterator<HashMap.Entry<String, Integer>> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            HashMap.Entry<String, Integer> entry = it2.next();
            if (entry.getValue() < 40) {
                it2.remove();
            }
        }
        System.out.println("After removal: " + map);
    }
}
